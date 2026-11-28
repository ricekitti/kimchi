package org.codehaus.janino;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.ErrorHandler;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.compiler.util.Numbers;
import org.codehaus.commons.compiler.util.SystemProperties;
import org.codehaus.commons.compiler.util.iterator.Iterables;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.Annotatable;
import org.codehaus.janino.util.ClassFile;

public class UnitCompiler {
   private static final Logger LOGGER = Logger.getLogger(UnitCompiler.class.getName());
   private static final int defaultTargetVersion = SystemProperties.getIntegerClassProperty(UnitCompiler.class, "defaultTargetVersion", -1);
   private static final int STRING_CONCAT_LIMIT = 3;
   public static final boolean JUMP_IF_TRUE = true;
   public static final boolean JUMP_IF_FALSE = false;
   private static final Pattern LOOKS_LIKE_TYPE_PARAMETER = Pattern.compile("\\p{javaUpperCase}+");
   private EnumSet<JaninoOption> options = EnumSet.noneOf(JaninoOption.class);
   private int targetVersion = -1;
   private static final Visitor.ArrayInitializerOrRvalueVisitor<Boolean, RuntimeException> MAY_HAVE_SIDE_EFFECTS_VISITOR = new Visitor.ArrayInitializerOrRvalueVisitor<Boolean, RuntimeException>() {
      final Visitor.LvalueVisitor<Boolean, RuntimeException> lvalueVisitor = new Visitor.LvalueVisitor<Boolean, RuntimeException>() {
         @Nullable
         public Boolean visitAmbiguousName(Java.AmbiguousName var1) {
            return false;
         }

         @Nullable
         public Boolean visitArrayAccessExpression(Java.ArrayAccessExpression var1) {
            return UnitCompiler.mayHaveSideEffects(var1.lhs, var1.index);
         }

         @Nullable
         public Boolean visitFieldAccess(Java.FieldAccess var1) {
            return false;
         }

         @Nullable
         public Boolean visitFieldAccessExpression(Java.FieldAccessExpression var1) {
            return false;
         }

         @Nullable
         public Boolean visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) {
            return false;
         }

         @Nullable
         public Boolean visitLocalVariableAccess(Java.LocalVariableAccess var1) {
            return false;
         }

         @Nullable
         public Boolean visitParenthesizedExpression(Java.ParenthesizedExpression var1) {
            return UnitCompiler.mayHaveSideEffects(var1.value);
         }
      };
      final Visitor.RvalueVisitor<Boolean, RuntimeException> rvalueVisitor = new Visitor.RvalueVisitor<Boolean, RuntimeException>() {
         @Nullable
         public Boolean visitLvalue(Java.Lvalue var1) {
            return var1.accept(lvalueVisitor);
         }

         @Nullable
         public Boolean visitArrayLength(Java.ArrayLength var1) {
            return UnitCompiler.mayHaveSideEffects(var1.lhs);
         }

         @Nullable
         public Boolean visitAssignment(Java.Assignment var1) {
            return true;
         }

         @Nullable
         public Boolean visitUnaryOperation(Java.UnaryOperation var1) {
            return UnitCompiler.mayHaveSideEffects(var1.operand);
         }

         @Nullable
         public Boolean visitBinaryOperation(Java.BinaryOperation var1) {
            return UnitCompiler.mayHaveSideEffects(var1.lhs, var1.rhs);
         }

         @Nullable
         public Boolean visitCast(Java.Cast var1) {
            return UnitCompiler.mayHaveSideEffects(var1.value);
         }

         @Nullable
         public Boolean visitClassLiteral(Java.ClassLiteral var1) {
            return false;
         }

         @Nullable
         public Boolean visitConditionalExpression(Java.ConditionalExpression var1) {
            return UnitCompiler.mayHaveSideEffects(var1.lhs, var1.mhs, var1.rhs);
         }

         @Nullable
         public Boolean visitCrement(Java.Crement var1) {
            return true;
         }

         @Nullable
         public Boolean visitInstanceof(Java.Instanceof var1) {
            return false;
         }

         @Nullable
         public Boolean visitMethodInvocation(Java.MethodInvocation var1) {
            return true;
         }

         @Nullable
         public Boolean visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) {
            return true;
         }

         @Nullable
         public Boolean visitIntegerLiteral(Java.IntegerLiteral var1) {
            return false;
         }

         @Nullable
         public Boolean visitFloatingPointLiteral(Java.FloatingPointLiteral var1) {
            return false;
         }

         @Nullable
         public Boolean visitBooleanLiteral(Java.BooleanLiteral var1) {
            return false;
         }

         @Nullable
         public Boolean visitCharacterLiteral(Java.CharacterLiteral var1) {
            return false;
         }

         @Nullable
         public Boolean visitStringLiteral(Java.StringLiteral var1) {
            return false;
         }

         @Nullable
         public Boolean visitTextBlock(Java.TextBlock var1) {
            return false;
         }

         @Nullable
         public Boolean visitNullLiteral(Java.NullLiteral var1) {
            return false;
         }

         @Nullable
         public Boolean visitSimpleConstant(Java.SimpleConstant var1) {
            return false;
         }

         @Nullable
         public Boolean visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) {
            return true;
         }

         @Nullable
         public Boolean visitNewArray(Java.NewArray var1) {
            return UnitCompiler.mayHaveSideEffects(var1.dimExprs);
         }

         @Nullable
         public Boolean visitNewInitializedArray(Java.NewInitializedArray var1) {
            return UnitCompiler.mayHaveSideEffects(var1.arrayInitializer);
         }

         @Nullable
         public Boolean visitNewClassInstance(Java.NewClassInstance var1) {
            return true;
         }

         @Nullable
         public Boolean visitParameterAccess(Java.ParameterAccess var1) {
            return false;
         }

         @Nullable
         public Boolean visitQualifiedThisReference(Java.QualifiedThisReference var1) {
            return false;
         }

         @Nullable
         public Boolean visitThisReference(Java.ThisReference var1) {
            return false;
         }

         @Nullable
         public Boolean visitLambdaExpression(Java.LambdaExpression var1) {
            return true;
         }

         @Nullable
         public Boolean visitMethodReference(Java.MethodReference var1) {
            return true;
         }

         @Nullable
         public Boolean visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) {
            return true;
         }

         @Nullable
         public Boolean visitArrayCreationReference(Java.ArrayCreationReference var1) {
            return false;
         }
      };

      @Nullable
      public Boolean visitRvalue(Java.Rvalue var1) {
         return var1.accept(this.rvalueVisitor);
      }

      @Nullable
      public Boolean visitArrayInitializer(Java.ArrayInitializer var1) {
         return UnitCompiler.mayHaveSideEffects(var1.values);
      }
   };
   public static final Object NOT_CONSTANT = IClass.NOT_CONSTANT;
   private static final Pattern TWO_E_31_INTEGER = Pattern.compile("2_*1_*4_*7_*4_*8_*3_*6_*4_*8");
   private static final Pattern TWO_E_63_LONG = Pattern.compile("9_*2_*2_*3_*3_*7_*2_*0_*3_*6_*8_*5_*4_*7_*7_*5_*8_*0_*8[lL]");
   @Nullable
   private Map<String, String[]> singleTypeImports;
   private final Map<String, IClass> onDemandImportableTypes = new HashMap<>();
   private static final Map<String, int[]> PRIMITIVE_WIDENING_CONVERSIONS = new HashMap<>();
   private static final Map<String, int[]> PRIMITIVE_NARROWING_CONVERSIONS = new HashMap<>();
   private static final int EQ = 0;
   private static final int NE = 1;
   private static final int LT = 2;
   private static final int GE = 3;
   private static final int GT = 4;
   private static final int LE = 5;
   @Nullable
   private CodeContext codeContext;
   @Nullable
   private ErrorHandler compileErrorHandler;
   private int compileErrorCount;
   @Nullable
   private WarningHandler warningHandler;
   private final Java.AbstractCompilationUnit abstractCompilationUnit;
   private final IClassLoader iClassLoader;
   @Nullable
   private UnitCompiler.ClassFileConsumer storesClassFiles;
   private boolean debugSource;
   private boolean debugLines;
   private boolean debugVars;

   public UnitCompiler(Java.AbstractCompilationUnit var1, IClassLoader var2) {
      this.abstractCompilationUnit = var1;
      this.iClassLoader = var2;
   }

   public EnumSet<JaninoOption> options() {
      return this.options;
   }

   public UnitCompiler options(EnumSet<JaninoOption> var1) {
      this.options = var1;
      return this;
   }

   public void setTargetVersion(int var1) {
      this.targetVersion = var1;
   }

   public Java.AbstractCompilationUnit getAbstractCompilationUnit() {
      return this.abstractCompilationUnit;
   }

   public void compileUnit(boolean var1, boolean var2, boolean var3, final Collection<ClassFile> var4) throws CompileException {
      this.compileUnit(var1, var2, var3, new UnitCompiler.ClassFileConsumer() {
         @Override
         public void consume(ClassFile var1) {
            var4.add(var1);
         }
      });
   }

   public void compileUnit(boolean var1, boolean var2, boolean var3, UnitCompiler.ClassFileConsumer var4) throws CompileException {
      this.debugSource = var1;
      this.debugLines = var2;
      this.debugVars = var3;
      if (this.storesClassFiles != null) {
         throw new IllegalStateException("\"UnitCompiler.compileUnit()\" is not reentrant");
      }

      this.storesClassFiles = var4;

      try {
         this.abstractCompilationUnit.accept(new Visitor.AbstractCompilationUnitVisitor<Void, CompileException>() {
            @Nullable
            public Void visitCompilationUnit(Java.CompilationUnit var1) throws CompileException {
               UnitCompiler.this.compile2(var1);
               return null;
            }

            @Nullable
            public Void visitModularCompilationUnit(Java.ModularCompilationUnit var1) throws CompileException {
               UnitCompiler.this.compile2(var1);
               return null;
            }
         });
         if (this.compileErrorCount > 0) {
            throw new CompileException(this.compileErrorCount + " error(s) while compiling unit \"" + this.abstractCompilationUnit.fileName + "\"", null);
         }
      } finally {
         this.storesClassFiles = null;
      }
   }

   private void compile2(Java.CompilationUnit var1) throws CompileException {
      for (Java.PackageMemberTypeDeclaration var3 : var1.packageMemberTypeDeclarations) {
         try {
            this.compile(var3);
         } catch (ClassFile.ClassFileException var5) {
            throw new CompileException(var5.getMessage(), var3.getLocation(), var5);
         } catch (RuntimeException var6) {
            throw new InternalCompilerException("Compiling \"" + var3 + "\" in " + var3.getLocation() + ": " + var6.getMessage(), var6);
         }
      }
   }

   private void compile2(Java.ModularCompilationUnit var1) throws CompileException {
      this.compileError("Compilation of modular compilation unit not implemented");
   }

   private void compile(Java.TypeDeclaration var1) throws CompileException {
      var1.accept(new Visitor.TypeDeclarationVisitor<Void, CompileException>() {
         @Nullable
         public Void visitAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitLocalClassDeclaration(Java.LocalClassDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitPackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitPackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitMemberClassDeclaration(Java.MemberClassDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitPackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitPackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitEnumConstant(Java.EnumConstant var1) throws CompileException {
            UnitCompiler.this.compileError("Compilation of enum constant NYI", var1.getLocation());
            return null;
         }

         @Nullable
         public Void visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws CompileException {
            UnitCompiler.this.compileError("Compilation of member annotation type declaration NYI", var1.getLocation());
            return null;
         }
      });
   }

   private void compile2(Java.PackageMemberClassDeclaration var1) throws CompileException {
      this.checkForConflictWithSingleTypeImport(var1.getName(), var1.getLocation());
      this.checkForNameConflictWithAnotherPackageMemberTypeDeclaration(var1);
      this.compile2((Java.AbstractClassDeclaration)var1);
   }

   private void compile2(Java.PackageMemberInterfaceDeclaration var1) throws CompileException {
      this.checkForConflictWithSingleTypeImport(var1.getName(), var1.getLocation());
      this.checkForNameConflictWithAnotherPackageMemberTypeDeclaration(var1);
      this.compile2((Java.InterfaceDeclaration)var1);
   }

   private void checkForNameConflictWithAnotherPackageMemberTypeDeclaration(Java.PackageMemberTypeDeclaration var1) throws CompileException {
      Java.CompilationUnit var2 = var1.getDeclaringCompilationUnit();
      String var3 = var1.getName();
      Java.PackageMemberTypeDeclaration var4 = var2.getPackageMemberTypeDeclaration(var3);
      if (var4 != null && var4 != var1) {
         this.compileError("Redeclaration of type \"" + var3 + "\", previously declared in " + var4.getLocation(), var1.getLocation());
      }
   }

   private void checkForConflictWithSingleTypeImport(String var1, Location var2) throws CompileException {
      String[] var3 = this.getSingleTypeImport(var1, var2);
      if (var3 != null) {
         this.compileError("Package member type declaration \"" + var1 + "\" conflicts with single-type-import \"" + Java.join(var3, ".") + "\"", var2);
      }
   }

   private void compile2(Java.AbstractClassDeclaration var1) throws CompileException {
      IClass var2 = this.resolve(var1);
      if (!(var1 instanceof Java.NamedClassDeclaration) || !((Java.NamedClassDeclaration)var1).isAbstract()) {
         IClass.IMethod[] var3 = var2.getIMethods();

         for (IClass.IMethod var7 : var3) {
            if (var7.isAbstract() && !"<clinit>".equals(var7.getName())) {
               IClass.IMethod var8 = var2.findIMethod(var7.getName(), var7.getParameterTypes());
               if (var8 == null || var8.isAbstract() || !var7.getReturnType().isAssignableFrom(var8.getReturnType())) {
                  this.compileError("Non-abstract class \"" + var2 + "\" must implement method \"" + var7 + "\"", var1.getLocation());
               }
            }
         }
      }

      short var15 = this.accessFlags(var1.getModifiers());
      if (var1 instanceof Java.PackageMemberTypeDeclaration) {
         var15 = (short)(var15 | 32);
      }

      if (var1 instanceof Java.EnumDeclaration) {
         var15 = (short)(var15 | 16384);
      }

      ClassFile var16 = this.newClassFile(var15, var2, var2.getSuperclass(), var2.getInterfaces());
      this.compileAnnotations(var1.getAnnotations(), var16, var16);
      if (var1.getEnclosingScope() instanceof Java.Block) {
         short var17 = var16.addConstantClassInfo(var2.getDescriptor());
         short var21 = this instanceof Java.NamedTypeDeclaration ? var16.addConstantUtf8Info(((Java.NamedTypeDeclaration)this).getName()) : 0;
         assert var1.getAnnotations().length == 0 : "NYI";
         var16.addInnerClassesAttributeEntry(new ClassFile.InnerClassesAttribute.Entry(var17, (short)0, var21, var15));
      } else if (var1.getEnclosingScope() instanceof Java.TypeDeclaration) {
         short var18 = var16.addConstantClassInfo(var2.getDescriptor());
         short var22 = var16.addConstantClassInfo(this.resolve((Java.TypeDeclaration)var1.getEnclosingScope()).getDescriptor());
         short var29 = var16.addConstantUtf8Info(((Java.MemberTypeDeclaration)var1).getName());
         var16.addInnerClassesAttributeEntry(new ClassFile.InnerClassesAttribute.Entry(var18, var22, var29, var15));
      }

      if (this.debugSource) {
         String var23 = var1.getLocation().getFileName();
         String var19;
         if (var23 != null) {
            var19 = new File(var23).getName();
         } else if (var1 instanceof Java.NamedTypeDeclaration) {
            var19 = ((Java.NamedTypeDeclaration)var1).getName() + ".java";
         } else {
            var19 = "ANONYMOUS.java";
         }

         var16.addSourceFileAttribute(var19);
      }

      if (var1 instanceof Java.DocCommentable && ((Java.DocCommentable)var1).hasDeprecatedDocTag()) {
         var16.addDeprecatedAttribute();
      }

      ArrayList var20 = new ArrayList();
      if (var1 instanceof Java.EnumDeclaration) {
         var var24 = (Java.AbstractClassDeclaration & Java.EnumDeclaration)var1;

         for (Java.EnumConstant var39 : var24.getConstants()) {
            Java.VariableDeclarator var9 = new Java.VariableDeclarator(
               var39.getLocation(),
               var39.name,
               0,
               new Java.NewClassInstance(var39.getLocation(), null, var2, var39.arguments != null ? var39.arguments : new Java.Rvalue[0])
            );
            Java.FieldDeclaration var10 = new Java.FieldDeclaration(
               var39.getLocation(),
               var39.getDocComment(),
               accessModifiers(var39.getLocation(), "public", "static", "final"),
               new Java.SimpleType(var39.getLocation(), var2),
               new Java.VariableDeclarator[]{var9}
            );
            var10.setDeclaringType(var24);
            var20.add(var10);
            this.addFields(var10, var16);
         }

         Location var31 = var24.getLocation();
         IClass var40 = this.resolve(var24);
         Java.FieldDeclaration var48 = new Java.FieldDeclaration(
            var31,
            null,
            accessModifiers(var31, "private", "static", "final"),
            new Java.SimpleType(var31, var40),
            new Java.VariableDeclarator[]{
               new Java.VariableDeclarator(
                  var31,
                  "ENUM$VALUES",
                  1,
                  new Java.NewArray(
                     var31,
                     new Java.SimpleType(var31, var40),
                     new Java.Rvalue[]{new Java.IntegerLiteral(var31, String.valueOf(var24.getConstants().size()))},
                     0
                  )
               )
            }
         );
         var24.addFieldDeclaration(var48);
      }

      for (Java.BlockStatement var32 : var1.fieldDeclarationsAndInitializers) {
         if (var32 instanceof Java.FieldDeclaration && ((Java.FieldDeclaration)var32).isStatic()
            || var32 instanceof Java.Initializer && ((Java.Initializer)var32).isStatic()) {
            var20.add(var32);
         }
      }

      if (var1 instanceof Java.EnumDeclaration) {
         Java.EnumDeclaration var26 = (Java.EnumDeclaration)var1;
         IClass var33 = this.resolve(var26);
         int var41 = 0;

         for (Java.EnumConstant var53 : var26.getConstants()) {
            var20.add(
               new Java.ExpressionStatement(
                  new Java.Assignment(
                     var53.getLocation(),
                     new Java.ArrayAccessExpression(
                        var53.getLocation(),
                        new Java.FieldAccessExpression(var53.getLocation(), new Java.SimpleType(var53.getLocation(), var33), "ENUM$VALUES"),
                        new Java.IntegerLiteral(var53.getLocation(), String.valueOf(var41++))
                     ),
                     "=",
                     new Java.FieldAccessExpression(var53.getLocation(), new Java.SimpleType(var53.getLocation(), var33), var53.name)
                  )
               )
            );
         }
      }

      this.maybeCreateInitMethod(var1, var16, var20);
      if (var1 instanceof Java.EnumDeclaration) {
         Java.EnumDeclaration var27 = (Java.EnumDeclaration)var1;
         Location var34 = var27.getLocation();
         int var42 = var27.getConstants().size();
         IClass var50 = this.resolve(var27);
         Java.VariableDeclarator var54 = new Java.VariableDeclarator(
            var34,
            "tmp",
            0,
            new Java.NewArray(var34, new Java.SimpleType(var34, var50), new Java.Rvalue[]{new Java.IntegerLiteral(var34, String.valueOf(var42))}, 0)
         );
         Java.LocalVariableDeclarationStatement var11 = new Java.LocalVariableDeclarationStatement(
            var34, new Java.Modifier[0], new Java.SimpleType(var34, this.iClassLoader.getArrayIClass(var50)), new Java.VariableDeclarator[]{var54}
         );
         Java.MethodDeclarator var12 = new Java.MethodDeclarator(
            var34,
            null,
            accessModifiers(var34, "public", "static"),
            null,
            new Java.ArrayType(new Java.SimpleType(var34, var50)),
            "values",
            new Java.FunctionDeclarator.FormalParameters(var34),
            new Java.Type[0],
            null,
            Arrays.asList(
               var11,
               new Java.ExpressionStatement(
                  new Java.MethodInvocation(
                     var34,
                     new Java.SimpleType(var34, this.iClassLoader.TYPE_java_lang_System),
                     "arraycopy",
                     new Java.Rvalue[]{
                        new Java.FieldAccessExpression(var34, new Java.SimpleType(var34, var50), "ENUM$VALUES"),
                        new Java.IntegerLiteral(var34, "0"),
                        new Java.LocalVariableAccess(var34, this.getLocalVariable(var11, var54)),
                        new Java.IntegerLiteral(var34, "0"),
                        new Java.IntegerLiteral(var34, String.valueOf(var42))
                     }
                  )
               ),
               new Java.ReturnStatement(var34, new Java.LocalVariableAccess(var34, this.getLocalVariable(var11, var54)))
            )
         );
         var12.setDeclaringType(var27);
         this.compile(var12, var16);
         Java.FunctionDeclarator.FormalParameter var61 = new Java.FunctionDeclarator.FormalParameter(
            var34, new Java.Modifier[0], new Java.SimpleType(var34, this.iClassLoader.TYPE_java_lang_String), "s"
         );
         Java.MethodDeclarator var13 = new Java.MethodDeclarator(
            var34,
            null,
            accessModifiers(var34, "public", "static"),
            null,
            new Java.SimpleType(var34, var50),
            "valueOf",
            new Java.FunctionDeclarator.FormalParameters(var34, new Java.FunctionDeclarator.FormalParameter[]{var61}, false),
            new Java.Type[0],
            null,
            Arrays.asList(
               new Java.ReturnStatement(
                  var34,
                  new Java.Cast(
                     var34,
                     new Java.SimpleType(var34, var50),
                     new Java.MethodInvocation(
                        var34,
                        new Java.SimpleType(var34, this.iClassLoader.TYPE_java_lang_Enum),
                        "valueOf",
                        new Java.Rvalue[]{new Java.ClassLiteral(var34, new Java.SimpleType(var34, var50)), new Java.ParameterAccess(var34, var61)}
                     )
                  )
               )
            )
         );
         var13.setEnclosingScope(var27);
         this.compile(var13, var16);
      }

      this.compileDeclaredMethods(var1, var16);
      int var28 = var1.getMethodDeclarations().size();
      Java.ConstructorDeclarator[] var35 = var1.getConstructors();
      int var43 = var1.syntheticFields.size();
      int var51 = var16.methodInfos.size();

      for (Java.ConstructorDeclarator var64 : var35) {
         this.compile(var64, var16);
      }

      if (var43 != var1.syntheticFields.size()) {
         var43 = var1.syntheticFields.size();

         while (var16.methodInfos.size() > var51) {
            var16.methodInfos.remove(var51);
         }

         for (Java.ConstructorDeclarator var65 : var35) {
            var65.iConstructor = null;
            this.compile(var65, var16);
         }

         assert var43 == var1.syntheticFields.size();
      }

      this.compileDeclaredMemberTypes(var1, var16);
      this.compileDeclaredMethods(var1, var16, var28);

      for (IClass.IMethod var57 : var2.getIMethods()) {
         if (!var57.isStatic() && var57.getAccess() != Access.PRIVATE) {
            IClass.IMethod var60 = var2.findIMethod(var57.getName(), var57.getParameterTypes());
            if (var60 != null && var57.getReturnType() != var60.getReturnType()) {
               try {
                  this.generateBridgeMethod(var16, var2, var57, var60);
               } catch (RuntimeException var14) {
                  throw new InternalCompilerException(
                     var1.getLocation(), "Generating bridge method from \"" + var57 + "\" to \"" + var60 + "\": " + var14.getMessage(), var14
                  );
               }
            }
         }
      }

      for (Java.FieldDeclaration var46 : Iterables.filterByClass(var1.getVariableDeclaratorsAndInitializers(), Java.FieldDeclaration.class)) {
         this.addFields(var46, var16);
      }

      for (IClass.IField var47 : var1.getSyntheticFields().values()) {
         var16.addFieldInfo((short)0, var47.getName(), rawTypeOf(var47.getType()).getDescriptor(), null);
      }

      this.addClassFile(var16);
   }

   private void addClassFile(ClassFile var1) {
      assert this.storesClassFiles != null;

      try {
         this.storesClassFiles.consume(var1);
      } catch (IOException var3) {
         throw new InternalCompilerException(var1.getThisClassName(), var3);
      }
   }

   private void addFields(Java.FieldDeclaration var1, ClassFile var2) throws CompileException {
      for (Java.VariableDeclarator var6 : var1.variableDeclarators) {
         Java.Type var7 = var1.type;

         for (int var8 = 0; var8 < var6.brackets; var8++) {
            var7 = new Java.ArrayType(var7);
         }

         Object var11 = var1.isFinal() && var6.initializer instanceof Java.Rvalue
            ? this.constantAssignmentConversion(var6.initializer, this.getConstantValue((Java.Rvalue)var6.initializer), this.getRawType(var7))
            : NOT_CONSTANT;
         short var9 = this.accessFlags(var1.modifiers);
         ClassFile.FieldInfo var10;
         if (var1.isPrivate()) {
            var9 = changeAccessibility(var9, (short)0);
            var10 = var2.addFieldInfo(var9, var6.name, this.getRawType(var7).getDescriptor(), var11 == NOT_CONSTANT ? null : var11);
         } else {
            var10 = var2.addFieldInfo(
               var1.getDeclaringType() instanceof Java.InterfaceDeclaration ? 25 : var9,
               var6.name,
               this.getRawType(var7).getDescriptor(),
               var11 == NOT_CONSTANT ? null : var11
            );
         }

         this.compileAnnotations(var1.getAnnotations(), var10, var2);
         if (var1.hasDeprecatedDocTag()) {
            var10.addAttribute(new ClassFile.DeprecatedAttribute(var2.addConstantUtf8Info("Deprecated")));
         }
      }
   }

   private void compile2(Java.AnonymousClassDeclaration var1) throws CompileException {
      this.compile2((Java.InnerClassDeclaration)var1);
   }

   private void compile2(Java.LocalClassDeclaration var1) throws CompileException {
      this.fakeCompileVariableDeclaratorsAndInitializers(var1);
      this.compile2((Java.InnerClassDeclaration)var1);
   }

   private void compile2(Java.InnerClassDeclaration var1) throws CompileException {
      List var2 = getOuterClasses(var1);
      int var3 = var2.size();
      if (var3 >= 2) {
         Java.TypeDeclaration var4 = (Java.TypeDeclaration)var2.get(1);
         var1.defineSyntheticField(new UnitCompiler.SimpleIField(this.resolve(var1), "this$" + (var3 - 2), this.resolve(var4)));
      }

      this.compile2((Java.AbstractClassDeclaration)var1);
   }

   private void fakeCompileVariableDeclaratorsAndInitializers(Java.AbstractClassDeclaration var1) throws CompileException {
      List var2 = var1.fieldDeclarationsAndInitializers;

      for (int var3 = 0; var3 < var2.size(); var3++) {
         Java.BlockStatement var4 = (Java.BlockStatement)var2.get(var3);
         this.fakeCompile(var4);
      }
   }

   private void compile2(Java.InterfaceDeclaration var1) throws CompileException {
      IClass var2 = this.resolve(var1);
      IClass[] var3 = rawTypesOf(var1.interfaces = this.getTypes(var1.extendedTypes));
      short var4 = this.accessFlags(var1.getModifiers());
      var4 = (short)(var4 | 512);
      var4 = (short)(var4 | 1024);
      if (var1 instanceof Java.AnnotationTypeDeclaration) {
         var4 = (short)(var4 | 8192);
      }

      if (var1 instanceof Java.MemberInterfaceDeclaration) {
         var4 = (short)(var4 | 8);
      }

      ClassFile var5 = this.newClassFile(var4, var2, this.iClassLoader.TYPE_java_lang_Object, var3);
      this.compileAnnotations(var1.getAnnotations(), var5, var5);
      if (this.debugSource) {
         String var7 = var1.getLocation().getFileName();
         String var6;
         if (var7 != null) {
            var6 = new File(var7).getName();
         } else {
            var6 = var1.getName() + ".java";
         }

         var5.addSourceFileAttribute(var6);
      }

      if (var1.hasDeprecatedDocTag()) {
         var5.addDeprecatedAttribute();
      }

      if (!var1.constantDeclarations.isEmpty()) {
         ArrayList var10 = new ArrayList();
         var10.addAll(var1.constantDeclarations);
         this.maybeCreateInitMethod(var1, var5, var10);
      }

      this.compileDeclaredMethods(var1, var5);

      for (Java.FieldDeclaration var12 : var1.constantDeclarations) {
         this.addFields(var12, var5);
      }

      this.compileDeclaredMemberTypes(var1, var5);
      this.addClassFile(var5);
   }

   private ClassFile newClassFile(short var1, IClass var2, @Nullable IClass var3, IClass[] var4) throws CompileException {
      ClassFile var5 = new ClassFile(var1, var2.getDescriptor(), var3 != null ? var3.getDescriptor() : null, IClass.getDescriptors(var4));
      int var6 = this.getTargetVersion();
      if (var6 < 6) {
         throw new CompileException("Cannot generate version " + var6 + " .class files", Location.NOWHERE);
      }

      var5.setVersion((short)(44 + var6), (short)0);
      return var5;
   }

   private void compileAnnotations(Java.Annotation[] var1, Annotatable var2, final ClassFile var3) throws CompileException {
      HashSet var4 = new HashSet();

      label42:
      for (Java.Annotation var8 : var1) {
         Java.Type var9 = var8.getType();
         final IClass var10 = this.getRawType(var9);
         IClass.IAnnotation[] var11 = var10.getIAnnotations();
         if (!var4.add(var10)) {
            this.compileError("Duplicate annotation \"" + var10 + "\"", var9.getLocation());
         }

         boolean var12 = false;

         for (IClass.IAnnotation var16 : var11) {
            if (var16.getAnnotationType() == this.iClassLoader.TYPE_java_lang_annotation_Retention) {
               Object var17 = var16.getElementValue("value");
               String var18 = ((IClass.IField)var17).getName();
               if ("SOURCE".equals(var18)) {
                  continue label42;
               }

               if ("CLASS".equals(var18)) {
                  var12 = false;
               } else {
                  if (!"RUNTIME".equals(var18)) {
                     throw new AssertionError(var18);
                  }

                  var12 = true;
               }
               break;
            }
         }

         final HashMap var19 = new HashMap();
         var8.accept(new Visitor.AnnotationVisitor<Void, CompileException>() {
            @Nullable
            public Void visitSingleElementAnnotation(Java.SingleElementAnnotation var1) throws CompileException {
               IClass.IMethod[] var2x = var10.getDeclaredIMethods("value");
               assert var2x.length == 1;
               boolean var3x = var2x[0].getReturnType().isArray();
               var19.put(var3.addConstantUtf8Info("value"), UnitCompiler.this.compileElementValue(var1.elementValue, var3, var3x));
               return null;
            }

            @Nullable
            public Void visitNormalAnnotation(Java.NormalAnnotation var1) throws CompileException {
               for (Java.ElementValuePair var5 : var1.elementValuePairs) {
                  IClass.IMethod[] var6 = var10.getDeclaredIMethods(var5.identifier);
                  assert var6.length == 1;
                  boolean var7 = var6[0].getReturnType().isArray();
                  var19.put(var3.addConstantUtf8Info(var5.identifier), UnitCompiler.this.compileElementValue(var5.elementValue, var3, var7));
               }

               return null;
            }

            @Nullable
            public Void visitMarkerAnnotation(Java.MarkerAnnotation var1) {
               return null;
            }
         });
         var2.addAnnotationsAttributeEntry(var12, var10.getDescriptor(), var19);
      }
   }

   private ClassFile.ElementValue compileElementValue(Java.ElementValue var1, final ClassFile var2, boolean var3) throws CompileException {
      ClassFile.ElementValue var4 = var1.accept(new Visitor.ElementValueVisitor<ClassFile.ElementValue, CompileException>() {
         public ClassFile.ElementValue visitRvalue(Java.Rvalue var1) throws CompileException {
            if (var1 instanceof Java.AmbiguousName) {
               Java.Rvalue var2x = UnitCompiler.this.reclassify((Java.AmbiguousName)var1).toRvalue();
               if (var2x instanceof Java.FieldAccess) {
                  Java.FieldAccess var3x = (Java.FieldAccess)var2x;
                  Java.Type var4x = var3x.lhs.toType();
                  if (var4x != null) {
                     IClass var5 = UnitCompiler.this.findTypeByName(var1.getLocation(), var4x.toString());
                     if (var5 == null) {
                        UnitCompiler.this.compileError("Cannot find enum \"" + var4x + "\"", var4x.getLocation());
                     } else if (var5.getSuperclass() == UnitCompiler.this.iClassLoader.TYPE_java_lang_Enum) {
                        return new ClassFile.EnumConstValue(var2.addConstantUtf8Info(var5.getDescriptor()), var2.addConstantUtf8Info(var3x.field.getName()));
                     }
                  }
               }
            }

            if (var1 instanceof Java.ClassLiteral) {
               return new ClassFile.ClassElementValue(var2.addConstantUtf8Info(UnitCompiler.this.getRawType(((Java.ClassLiteral)var1).type).getDescriptor()));
            } else {
               Object var6 = UnitCompiler.this.getConstantValue(var1);
               if (var6 == UnitCompiler.NOT_CONSTANT) {
                  throw new CompileException("\"" + var1 + "\" is not a constant expression", var1.getLocation());
               } else if (var6 == null) {
                  throw new CompileException("Null literal not allowed as element value", var1.getLocation());
               } else if (var6 instanceof Boolean) {
                  return new ClassFile.BooleanElementValue(var2.addConstantIntegerInfo((Boolean)var6 ? 1 : 0));
               } else if (var6 instanceof Byte) {
                  return new ClassFile.ByteElementValue(var2.addConstantIntegerInfo((Byte)var6));
               } else if (var6 instanceof Short) {
                  return new ClassFile.ShortElementValue(var2.addConstantIntegerInfo((Short)var6));
               } else if (var6 instanceof Integer) {
                  return new ClassFile.IntElementValue(var2.addConstantIntegerInfo((Integer)var6));
               } else if (var6 instanceof Long) {
                  return new ClassFile.LongElementValue(var2.addConstantLongInfo((Long)var6));
               } else if (var6 instanceof Float) {
                  return new ClassFile.FloatElementValue(var2.addConstantFloatInfo((Float)var6));
               } else if (var6 instanceof Double) {
                  return new ClassFile.DoubleElementValue(var2.addConstantDoubleInfo((Double)var6));
               } else if (var6 instanceof Character) {
                  return new ClassFile.CharElementValue(var2.addConstantIntegerInfo((Character)var6));
               } else if (var6 instanceof String) {
                  return new ClassFile.StringElementValue(var2.addConstantUtf8Info((String)var6));
               } else {
                  throw new AssertionError(var6);
               }
            }
         }

         public ClassFile.ElementValue visitAnnotation(Java.Annotation var1) throws CompileException {
            final IClass var2x = UnitCompiler.this.getRawType(var1.getType());
            short var3x = var2.addConstantUtf8Info(var2x.getDescriptor());
            final HashMap var4x = new HashMap();
            var1.accept(new Visitor.AnnotationVisitor<Void, CompileException>() {
               @Nullable
               public Void visitMarkerAnnotation(Java.MarkerAnnotation var1) {
                  return null;
               }

               @Nullable
               public Void visitSingleElementAnnotation(Java.SingleElementAnnotation var1) throws CompileException {
                  IClass.IMethod[] var2xx = var2x.getDeclaredIMethods("value");
                  assert var2xx.length == 1;
                  boolean var3x = var2xx[0].getReturnType().isArray();
                  var4.put(var2.addConstantUtf8Info("value"), UnitCompiler.this.compileElementValue(var1.elementValue, var2, var3x));
                  return null;
               }

               @Nullable
               public Void visitNormalAnnotation(Java.NormalAnnotation var1) throws CompileException {
                  for (Java.ElementValuePair var5 : var1.elementValuePairs) {
                     IClass.IMethod[] var6 = var2x.getDeclaredIMethods(var5.identifier);
                     assert var6.length == 1;
                     boolean var7 = Descriptor.isArrayReference(var6[0].getDescriptor().returnFd);
                     var4.put(var2.addConstantUtf8Info(var5.identifier), UnitCompiler.this.compileElementValue(var5.elementValue, var2, var7));
                  }

                  return null;
               }
            });
            return new ClassFile.Annotation(var3x, var4x);
         }

         public ClassFile.ElementValue visitElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws CompileException {
            ClassFile.ElementValue[] var2x = new ClassFile.ElementValue[var1.elementValues.length];

            for (int var3x = 0; var3x < var1.elementValues.length; var3x++) {
               var2x[var3x] = UnitCompiler.this.compileElementValue(var1.elementValues[var3x], var2, false);
            }

            return new ClassFile.ArrayElementValue(var2x);
         }
      });
      if (var3 && var4 instanceof ClassFile.ConstantElementValue) {
         ClassFile.ElementValue[] var5 = new ClassFile.ElementValue[]{var4};
         var4 = new ClassFile.ArrayElementValue(var5);
      }

      assert var4 != null;
      return var4;
   }

   private void maybeCreateInitMethod(Java.TypeDeclaration var1, ClassFile var2, List<Java.BlockStatement> var3) throws CompileException {
      if (this.generatesCode2(var3)) {
         Java.MethodDeclarator var4 = new Java.MethodDeclarator(
            var1.getLocation(),
            null,
            accessModifiers(var1.getLocation(), "static", "public"),
            null,
            new Java.PrimitiveType(var1.getLocation(), Java.Primitive.VOID),
            "<clinit>",
            new Java.FunctionDeclarator.FormalParameters(var1.getLocation()),
            new Java.ReferenceType[0],
            null,
            var3
         );
         var4.setDeclaringType(var1);
         this.compile(var4, var2);
      }
   }

   private void compileDeclaredMemberTypes(Java.TypeDeclaration var1, ClassFile var2) throws CompileException {
      for (Java.MemberTypeDeclaration var4 : var1.getMemberTypeDeclarations()) {
         this.compile(var4);
         short var5 = var2.addConstantClassInfo(this.resolve(var4).getDescriptor());
         short var6 = var2.addConstantClassInfo(this.resolve(var1).getDescriptor());
         short var7 = var2.addConstantUtf8Info(var4.getName());
         var2.addInnerClassesAttributeEntry(new ClassFile.InnerClassesAttribute.Entry(var5, var6, var7, this.accessFlags(var4.getModifiers())));
      }
   }

   private void compileDeclaredMethods(Java.TypeDeclaration var1, ClassFile var2) throws CompileException {
      this.compileDeclaredMethods(var1, var2, 0);
   }

   private void compileDeclaredMethods(Java.TypeDeclaration var1, ClassFile var2, int var3) throws CompileException {
      for (int var4 = var3; var4 < var1.getMethodDeclarations().size(); var4++) {
         Java.MethodDeclarator var5 = var1.getMethodDeclarations().get(var4);
         IClass.IMethod var6 = this.toIMethod(var5);
         boolean var7 = this.overridesMethodFromSupertype(var6, this.resolve(var5.getDeclaringType()));
         boolean var8 = this.hasAnnotation(var5, this.iClassLoader.TYPE_java_lang_Override);
         if (var7 && !var8 && !(var1 instanceof Java.InterfaceDeclaration)) {
            this.warning("MO", "Missing @Override", var5.getLocation());
         } else if (!var7 && var8) {
            this.compileError("Method does not override a method declared in a supertype", var5.getLocation());
         }

         this.compile(var5, var2);
      }
   }

   private boolean hasAnnotation(Java.FunctionDeclarator var1, IClass var2) throws CompileException {
      for (Java.Annotation var4 : Iterables.filterByClass(var1.getModifiers(), Java.Annotation.class)) {
         if (this.getType(var4.getType()) == var2) {
            return true;
         }
      }

      return false;
   }

   private boolean overridesMethodFromSupertype(IClass.IMethod var1, IClass var2) throws CompileException {
      IClass var3 = var2.getSuperclass();
      if (var3 != null && this.overridesMethod(var1, var3)) {
         return true;
      }

      IClass[] var8 = var2.getInterfaces();

      for (IClass var7 : var8) {
         if (this.overridesMethod(var1, var7)) {
            return true;
         }
      }

      return var8.length == 0 && var2.isInterface() ? this.overridesMethod(var1, this.iClassLoader.TYPE_java_lang_Object) : false;
   }

   private boolean overridesMethod(IClass.IMethod var1, IClass var2) throws CompileException {
      IClass.IMethod[] var3 = var2.getDeclaredIMethods(var1.getName());

      for (IClass.IMethod var7 : var3) {
         if (Arrays.equals(var1.getParameterTypes(), var7.getParameterTypes())) {
            return true;
         }
      }

      return this.overridesMethodFromSupertype(var1, var2);
   }

   private void generateBridgeMethod(ClassFile var1, IClass var2, IClass.IMethod var3, IClass.IMethod var4) throws CompileException {
      if (var3.getReturnType().isAssignableFrom(var4.getReturnType()) && var4.getReturnType() != IClass.VOID) {
         ClassFile.MethodInfo var5 = var1.addMethodInfo((short)4097, var3.getName(), var3.getDescriptor());
         IClass[] var6 = var3.getThrownExceptions();
         if (var6.length > 0) {
            short var7 = var1.addConstantUtf8Info("Exceptions");
            short[] var8 = new short[var6.length];

            for (int var9 = 0; var9 < var6.length; var9++) {
               var8[var9] = var1.addConstantClassInfo(var6[var9].getDescriptor());
            }

            var5.addAttribute(new ClassFile.ExceptionsAttribute(var7, var8));
         }

         CodeContext var18 = new CodeContext(var5.getClassFile());
         CodeContext var19 = this.replaceCodeContext(var18);

         try {
            var18.saveLocalVariables();
            this.allocateLocalVariableSlotAndMarkAsInitialized(var4.getDeclaringIClass(), "this");
            IClass[] var20 = var4.getParameterTypes();
            Java.LocalVariableSlot[] var10 = new Java.LocalVariableSlot[var20.length];

            for (int var11 = 0; var11 < var20.length; var11++) {
               var10[var11] = this.allocateLocalVariableSlotAndMarkAsInitialized(var20[var11], "param" + var11);
            }

            this.load(Java.Located.NOWHERE, var2, 0);

            for (Java.LocalVariableSlot var14 : var10) {
               this.load(Java.Located.NOWHERE, var14.getType(), var14.getSlotIndex());
            }

            this.invokeMethod(Java.Located.NOWHERE, var4);
            this.xreturn(Java.Located.NOWHERE, var3.getReturnType());
         } finally {
            this.replaceCodeContext(var19);
         }

         var5.addAttribute(var18.newCodeAttribute(1 + var4.getParameterTypes().length, false, false));
      } else {
         this.compileError("The return type of \"" + var4 + "\" is incompatible with that of \"" + var3 + "\"");
      }
   }

   private boolean compile(Java.BlockStatement var1) throws CompileException {
      try {
         Boolean var2 = var1.accept(new Visitor.BlockStatementVisitor<Boolean, CompileException>() {
            public Boolean visitInitializer(Java.Initializer var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitFieldDeclaration(Java.FieldDeclaration var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitLabeledStatement(Java.LabeledStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitBlock(Java.Block var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitExpressionStatement(Java.ExpressionStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitIfStatement(Java.IfStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitForStatement(Java.ForStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitForEachStatement(Java.ForEachStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitWhileStatement(Java.WhileStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitTryStatement(Java.TryStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitSwitchStatement(Java.SwitchStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitSynchronizedStatement(Java.SynchronizedStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitDoStatement(Java.DoStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitReturnStatement(Java.ReturnStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitThrowStatement(Java.ThrowStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitBreakStatement(Java.BreakStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitContinueStatement(Java.ContinueStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitAssertStatement(Java.AssertStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitEmptyStatement(Java.EmptyStatement var1) {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }

            public Boolean visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws CompileException {
               return UnitCompiler.this.compile2(var1);
            }
         });
         assert var2 != null;
         return var2;
      } catch (RuntimeException var3) {
         throw new RuntimeException(var1.getLocation().toString(), var3);
      }
   }

   private boolean fakeCompile(Java.BlockStatement var1) throws CompileException {
      CodeContext.Offset var2 = this.getCodeContext().newOffset();
      boolean var3 = this.compile(var1);
      CodeContext.Offset var4 = this.getCodeContext().newOffset();
      this.getCodeContext().removeCode(var2, var4);
      return var3;
   }

   private CodeContext getCodeContext() {
      assert this.codeContext != null;
      return this.codeContext;
   }

   private boolean compile2(Java.Initializer var1) throws CompileException {
      this.buildLocalVariableMap(var1.block, new HashMap<>());
      return this.compile(var1.block);
   }

   private boolean compile2(Java.Block var1) throws CompileException {
      this.getCodeContext().saveLocalVariables();

      try {
         return this.compileStatements(var1.statements);
      } finally {
         this.getCodeContext().restoreLocalVariables();
      }
   }

   private boolean compileStatements(List<? extends Java.BlockStatement> var1) throws CompileException {
      boolean var2 = true;

      for (Java.BlockStatement var4 : var1) {
         if (!var2 && this.generatesCode(var4)) {
            this.compileError("Statement is unreachable", var4.getLocation());
            break;
         }

         try {
            var2 = this.compile(var4);
         } catch (RuntimeException var6) {
            throw new RuntimeException(var4.getLocation().toString(), var6);
         } catch (AssertionError var7) {
            throw new InternalCompilerException(var4.getLocation(), null, var7);
         }
      }

      return var2;
   }

   private boolean compile2(Java.DoStatement var1) throws CompileException {
      Object var2 = this.getConstantValue(var1.condition);
      if (var2 != NOT_CONSTANT) {
         if (Boolean.TRUE.equals(var2)) {
            this.warning(
               "DSTC", "Condition of DO statement is always TRUE; the proper way of declaring an unconditional loop is \"for (;;)\"", var1.getLocation()
            );
            return this.compileUnconditionalLoop(var1, var1.body, null);
         }

         this.warning("DSNR", "DO statement never repeats", var1.getLocation());
      }

      CodeContext.Offset var3 = this.getCodeContext().newBasicBlock();
      assert var1.whereToBreak == null;
      assert var1.whereToContinue == null;
      this.getCodeContext().saveLocalVariables();

      try {
         if (!this.compile(var1.body) && var1.whereToContinue == null) {
            this.warning("DSNTC", "\"do\" statement never tests its condition", var1.getLocation());
            CodeContext.Offset var10 = var1.whereToBreak;
            if (var10 == null) {
               return false;
            }

            var10.set();
            return true;
         } else {
            CodeContext.Offset var4 = var1.whereToContinue;
            if (var4 != null) {
               var4.set();
            }

            this.compileBoolean(var1.condition, var3, true);
            CodeContext.Offset var5 = var1.whereToBreak;
            if (var5 != null) {
               var5.set();
            }

            return true;
         }
      } finally {
         var1.whereToBreak = null;
         var1.whereToContinue = null;
         this.getCodeContext().restoreLocalVariables();
      }
   }

   private boolean compile2(Java.ForStatement var1) throws CompileException {
      this.getCodeContext().saveLocalVariables();

      try {
         Java.BlockStatement var2 = var1.init;
         Java.Rvalue[] var3 = var1.update;
         Java.Rvalue var4 = var1.condition;
         if (var2 != null) {
            this.compile(var2);
         }

         if (var4 == null) {
            return this.compileUnconditionalLoop(var1, var1.body, var3);
         }

         Object var5 = this.getConstantValue(var4);
         if (var5 != NOT_CONSTANT) {
            if (Boolean.TRUE.equals(var5)) {
               this.warning(
                  "FSTC", "Condition of FOR statement is always TRUE; the proper way of declaring an unconditional loop is \"for (;;)\"", var1.getLocation()
               );
               return this.compileUnconditionalLoop(var1, var1.body, var3);
            }

            this.warning("FSNR", "FOR statement never repeats", var1.getLocation());
         }

         CodeContext.BasicBlock var6 = this.getCodeContext().new BasicBlock();
         StackMap var7 = this.codeContext.currentInserter().getStackMap();
         this.gotO(var1, var6);
         var1.whereToContinue = null;
         this.codeContext.currentInserter().setStackMap(var7);
         CodeContext.Offset var8 = this.getCodeContext().newBasicBlock();
         boolean var9 = this.compile(var1.body);
         if (var1.whereToContinue != null) {
            var1.whereToContinue.set();
         }

         if (var3 != null) {
            if (!var9 && var1.whereToContinue == null) {
               this.warning("FUUR", "For update is unreachable", var1.getLocation());
            } else {
               for (Java.Rvalue var13 : var3) {
                  this.compile(var13);
               }
            }
         }

         var1.whereToContinue = null;
         var6.set();
         this.compileBoolean(var4, var8, true);
      } finally {
         this.getCodeContext().restoreLocalVariables();
      }

      if (var1.whereToBreak != null) {
         var1.whereToBreak.set();
         var1.whereToBreak = null;
      }

      return true;
   }

   private boolean compile2(Java.ForEachStatement var1) throws CompileException {
      IType var2 = this.getType(var1.expression);
      if (isArray(var2)) {
         this.getCodeContext().saveLocalVariables();

         try {
            StackMap var3 = this.getCodeContext().currentInserter().getStackMap();
            Java.LocalVariable var4 = this.getLocalVariable(var1.currentElement, false);
            var4.setSlot(this.allocateLocalVariableSlot(var4.type, var1.currentElement.name));
            this.compileGetValue(var1.expression);
            short var5 = this.getCodeContext().allocateLocalVariable((short)1);
            this.store(var1.expression, var2, var5);
            this.consT(var1, 0);
            Java.LocalVariable var6 = this.allocateLocalVariable(false, IClass.INT);
            this.store(var1, var6);
            StackMap var7 = this.getCodeContext().currentInserter().getStackMap();
            CodeContext.BasicBlock var8 = this.getCodeContext().new BasicBlock();
            this.gotO(var1, var8);
            this.codeContext.currentInserter().setStackMap(var7);
            var1.whereToContinue = null;
            CodeContext.Offset var9 = this.getCodeContext().newBasicBlock();
            this.load(var1, var2, var5);
            this.load(var1, var6);
            IType var10 = getComponentType(var2);
            assert var10 != null;
            this.xaload(var1.currentElement, var10);
            this.assignmentConversion(var1.currentElement, var10, var4.type, null);
            this.store(var1, var4);
            boolean var11 = this.compile(var1.body);
            if (var1.whereToContinue != null) {
               var1.whereToContinue.set();
            }

            if (!var11 && var1.whereToContinue == null) {
               this.warning("FUUR", "For update is unreachable", var1.getLocation());
            } else {
               this.iinc(var1, var6, "++");
            }

            var1.whereToContinue = null;
            var8.set();
            this.load(var1, var6);
            this.load(var1, var2, var5);
            this.arraylength(var1);
            this.if_icmpxx(var1, 2, var9);
            this.getCodeContext().currentInserter().setStackMap(var3);
         } finally {
            this.getCodeContext().restoreLocalVariables();
         }

         if (var1.whereToBreak != null) {
            var1.whereToBreak.set();
            var1.whereToBreak = null;
         }
      } else if (isAssignableFrom(this.iClassLoader.TYPE_java_lang_Iterable, var2)) {
         this.getCodeContext().saveLocalVariables();

         try {
            StackMap var20 = this.getCodeContext().currentInserter().getStackMap();
            this.compileGetValue(var1.expression);
            this.invokeMethod(var1.expression, this.iClassLoader.METH_java_lang_Iterable__iterator);
            Java.LocalVariable var21 = this.allocateLocalVariable(false, this.iClassLoader.TYPE_java_util_Iterator);
            this.store(var1, var21);
            CodeContext.BasicBlock var22 = this.getCodeContext().new BasicBlock();
            StackMap var23 = this.codeContext.currentInserter().getStackMap();
            this.gotO(var1, var22);
            this.codeContext.currentInserter().setStackMap(var23);
            Java.LocalVariable var24 = this.getLocalVariable(var1.currentElement, false);
            var24.setSlot(this.allocateLocalVariableSlot(var24.type, var1.currentElement.name));
            var1.whereToContinue = null;
            CodeContext.Offset var25 = this.getCodeContext().newBasicBlock();
            this.load(var1, var21);
            this.invokeMethod(var1.expression, this.iClassLoader.METH_java_util_Iterator__next);
            IClass var26 = this.isBoxingConvertible(var24.type);
            if (var26 != null) {
               this.checkcast(var1.currentElement, var26);
               this.unboxingConversion(var1.currentElement, var26, (IClass)var24.type);
            } else if (!this.tryAssignmentConversion(var1.currentElement, this.iClassLoader.TYPE_java_lang_Object, var24.type, null)
               && !this.tryNarrowingReferenceConversion(var1.currentElement, this.iClassLoader.TYPE_java_lang_Object, var24.type)) {
               throw new InternalCompilerException(var1.getLocation(), "Don't know how to convert to " + var24.type);
            }

            this.store(var1, var24);
            boolean var27 = this.compile(var1.body);
            if (var1.whereToContinue != null) {
               var1.whereToContinue.set();
            }

            if (!var27 && var1.whereToContinue == null) {
               this.warning("FUUR", "For update is unreachable", var1.getLocation());
            }

            var1.whereToContinue = null;
            var22.set();
            this.load(var1, var21);
            this.invokeMethod(var1.expression, this.iClassLoader.METH_java_util_Iterator__hasNext);
            this.ifxx(var1, 1, var25);
            this.getCodeContext().currentInserter().setStackMap(var20);
         } finally {
            this.getCodeContext().restoreLocalVariables();
         }

         if (var1.whereToBreak != null) {
            var1.whereToBreak.set();
            var1.whereToBreak = null;
         }
      } else {
         this.compileError("Cannot iterate over \"" + var2 + "\"", var1.expression.getLocation());
      }

      return true;
   }

   private Java.LocalVariable allocateLocalVariable(boolean var1, IType var2) {
      Java.LocalVariable var3 = new Java.LocalVariable(var1, var2);
      var3.setSlot(this.allocateLocalVariableSlot(var2, null));
      return var3;
   }

   private Java.LocalVariable allocateLocalVariableAndMarkAsInitialized(boolean var1, IType var2) {
      Java.LocalVariable var3 = new Java.LocalVariable(var1, var2);
      var3.setSlot(this.allocateLocalVariableSlotAndMarkAsInitialized(var2, null));
      return var3;
   }

   private boolean compile2(Java.WhileStatement var1) throws CompileException {
      Object var2 = this.getConstantValue(var1.condition);
      if (var2 != NOT_CONSTANT) {
         if (Boolean.TRUE.equals(var2)) {
            this.warning(
               "WSTC", "Condition of WHILE statement is always TRUE; the proper way of declaring an unconditional loop is \"for (;;)\"", var1.getLocation()
            );
            return this.compileUnconditionalLoop(var1, var1.body, null);
         }

         this.warning("WSNR", "WHILE statement never repeats", var1.getLocation());
      }

      assert var1.whereToBreak == null;
      assert var1.whereToContinue == null;
      CodeContext.BasicBlock var5 = this.getCodeContext().new BasicBlock();
      this.gotO(var1, var5);
      CodeContext.Offset var3 = this.getCodeContext().newBasicBlock();
      CodeContext.Inserter var4 = this.codeContext.newInserter();
      var5.set();
      this.compileBoolean(var1.condition, var3, true);
      this.getCodeContext().saveLocalVariables();

      try {
         try {
            StackMap var15 = this.codeContext.currentInserter().getStackMap();
            this.codeContext.pushInserter(var4);
            this.codeContext.currentInserter().setStackMap(var15);
            if (!this.compile(var1.body) && var1.whereToContinue == null) {
               this.warning("DSNTC", "\"where\" statement never repeats", var1.getLocation());
            }

            CodeContext.Offset var6 = var1.whereToContinue;
            if (var6 != null) {
               var6.set();
            }
         } finally {
            this.codeContext.popInserter();
         }

         CodeContext.Offset var16 = var1.whereToBreak;
         if (var16 != null) {
            var16.set();
         }

         return true;
      } finally {
         var1.whereToBreak = null;
         var1.whereToContinue = null;
         this.getCodeContext().restoreLocalVariables();
      }
   }

   private boolean compileUnconditionalLoop(Java.ContinuableStatement var1, Java.BlockStatement var2, @Nullable Java.Rvalue[] var3) throws CompileException {
      if (var3 != null) {
         return this.compileUnconditionalLoopWithUpdate(var1, var2, var3);
      }

      assert var1.whereToBreak == null;
      assert var1.whereToContinue == null;
      this.getCodeContext().saveLocalVariables();

      try {
         CodeContext.Offset var4 = var1.whereToContinue = this.getCodeContext().newBasicBlock();
         if (this.compile(var2)) {
            this.gotO(var1, var4);
         }

         CodeContext.Offset var5 = var1.whereToBreak;
         if (var5 == null) {
            return false;
         }

         var5.set();
         return true;
      } finally {
         var1.whereToBreak = null;
         var1.whereToContinue = null;
         this.getCodeContext().restoreLocalVariables();
      }
   }

   private boolean compileUnconditionalLoopWithUpdate(Java.ContinuableStatement var1, Java.BlockStatement var2, Java.Rvalue[] var3) throws CompileException {
      var1.whereToContinue = null;
      CodeContext.Offset var4 = this.getCodeContext().newBasicBlock();
      boolean var5 = this.compile(var2);
      if (var1.whereToContinue != null) {
         var1.whereToContinue.set();
      }

      if (!var5 && var1.whereToContinue == null) {
         this.warning("LUUR", "Loop update is unreachable", var3[0].getLocation());
      } else {
         for (Java.Rvalue var9 : var3) {
            this.compile(var9);
         }

         this.gotO(var1, var4);
         this.getCodeContext().currentInserter().setStackMap(null);
      }

      var1.whereToContinue = null;
      CodeContext.Offset var10 = var1.whereToBreak;
      if (var10 == null) {
         return false;
      }

      var10.set();
      var1.whereToBreak = null;
      return true;
   }

   private boolean compile2(Java.LabeledStatement var1) throws CompileException {
      assert var1.whereToBreak == null;
      this.getCodeContext().saveLocalVariables();

      try {
         boolean var2 = this.compile(var1.body);
         CodeContext.Offset var3 = var1.whereToBreak;
         if (var3 == null) {
            return var2;
         }

         var3.set();
         return true;
      } finally {
         var1.whereToBreak = null;
         this.getCodeContext().restoreLocalVariables();
      }
   }

   private boolean compile2(Java.SwitchStatement var1) throws CompileException {
      short var3 = -1;
      StackMap var4 = this.codeContext.currentInserter().getStackMap();
      IType var5 = this.getType(var1.condition);
      UnitCompiler.SwitchKind var2;
      if (this.iClassLoader.TYPE_java_lang_String == var5) {
         var2 = UnitCompiler.SwitchKind.STRING;
      } else if (isAssignableFrom(this.iClassLoader.TYPE_java_lang_Enum, var5)) {
         var2 = UnitCompiler.SwitchKind.ENUM;
      } else {
         var2 = UnitCompiler.SwitchKind.INT;
      }

      TreeMap var6 = new TreeMap();
      CodeContext.Offset var7 = null;
      CodeContext.Offset[] var8 = new CodeContext.Offset[var1.sbsgs.size()];

      for (int var9 = 0; var9 < var1.sbsgs.size(); var9++) {
         Java.SwitchStatement.SwitchBlockStatementGroup var10 = var1.sbsgs.get(var9);
         var8[var9] = this.getCodeContext().new BasicBlock();

         for (Java.Rvalue var12 : var10.caseLabels) {
            switch (var2) {
               case ENUM:
                  if (!(var12 instanceof Java.AmbiguousName)) {
                     this.compileError("Case label must be an enum constant", var12.getLocation());
                     Integer var35 = 99;
                  } else {
                     String[] var39 = ((Java.AmbiguousName)var12).identifiers;
                     if (var39.length != 1) {
                        this.compileError("Case label must be a plain enum constant", var12.getLocation());
                        Integer var34 = 99;
                     } else {
                        String var15 = var39[0];
                        int var16 = 0;
                        IClass.IField[] var17 = rawTypeOf(var5).getDeclaredIFields();
                        int var18 = var17.length;
                        int var19 = 0;

                        while (true) {
                           Integer var33;
                           label183:
                           if (var19 < var18) {
                              IClass.IField var20 = var17[var19];
                              if (var20.getAccess() == Access.PUBLIC && var20.isStatic()) {
                                 if (var20.getName().equals(var15)) {
                                    var33 = var16;
                                    break label183;
                                 }

                                 var16++;
                              }

                              var19++;
                              continue;
                           } else {
                              this.compileError("Unknown enum constant \"" + var15 + "\"", var12.getLocation());
                              var33 = 99;
                           }

                           if (var6.containsKey(var33)) {
                              this.compileError("Duplicate \"case\" switch label value", var12.getLocation());
                           }

                           var6.put(var33, var8[var9]);
                           break;
                        }
                     }
                  }
                  break;
               case INT:
                  Object var38 = this.getConstantValue(var12);
                  if (var38 == NOT_CONSTANT) {
                     this.compileError("Value of 'case' label does not pose a constant value", var12.getLocation());
                     Integer var31 = 99;
                  } else {
                     Integer var32;
                     if (var38 instanceof Integer) {
                        var32 = (Integer)var38;
                     } else if (var38 instanceof Number) {
                        var32 = ((Number)var38).intValue();
                     } else if (var38 instanceof Character) {
                        var32 = Integer.valueOf((Character)var38);
                     } else {
                        this.compileError("Value of case label must be a char, byte, short or int constant", var12.getLocation());
                        var32 = 99;
                     }

                     if (var6.containsKey(var32)) {
                        this.compileError("Duplicate \"case\" switch label value", var12.getLocation());
                     }

                     var6.put(var32, var8[var9]);
                  }
                  break;
               case STRING:
                  Object var14 = this.getConstantValue(var12);
                  if (!(var14 instanceof String)) {
                     this.compileError("Value of 'case' label is not a string constant", var12.getLocation());
                     Integer var13 = 99;
                  } else {
                     Integer var30 = var14.hashCode();
                     if (!var6.containsKey(var30)) {
                        var6.put(var30, this.getCodeContext().new BasicBlock());
                     }
                  }
                  break;
               default:
                  throw new AssertionError(var2);
            }
         }

         if (var10.hasDefaultLabel) {
            if (var7 != null) {
               this.compileError("Duplicate \"default\" switch label", var10.getLocation());
            }

            var7 = var8[var9];
         }
      }

      if (var7 == null) {
         var7 = this.getWhereToBreak(var1);
      }

      this.compileGetValue(var1.condition);
      switch (var2) {
         case ENUM:
            this.invokeMethod(var1, this.iClassLoader.METH_java_lang_Enum__ordinal);
            break;
         case INT:
            this.assignmentConversion(var1, var5, IClass.INT, null);
            break;
         case STRING:
            this.dup(var1);
            var3 = this.getCodeContext().allocateLocalVariable((short)1);
            this.store(var1, this.iClassLoader.TYPE_java_lang_String, var3);
            this.invokeMethod(var1, this.iClassLoader.METH_java_lang_String__hashCode);
            break;
         default:
            throw new AssertionError(var2);
      }

      if (var6.isEmpty()) {
         this.pop(var1, IClass.INT);
      } else if ((Integer)var6.firstKey() + var6.size() >= (Integer)var6.lastKey() - var6.size()) {
         this.tableswitch(var1, var6, var7);
      } else {
         this.lookupswitch(var1, var6, var7);
      }

      if (var2 == UnitCompiler.SwitchKind.STRING) {
         StackMap var21 = this.codeContext.currentInserter().getStackMap();

         for (Entry var26 : var6.entrySet()) {
            Integer var28 = (Integer)var26.getKey();
            CodeContext.Offset var36 = (CodeContext.Offset)var26.getValue();
            var36.set();
            HashSet var40 = new HashSet();

            for (int var41 = 0; var41 < var1.sbsgs.size(); var41++) {
               Java.SwitchStatement.SwitchBlockStatementGroup var42 = var1.sbsgs.get(var41);
               this.codeContext.currentInserter().setStackMap(var21);

               for (Java.Rvalue var44 : var42.caseLabels) {
                  String var45 = (String)this.getConstantValue(var44);
                  assert var45 != null;
                  if (!var40.add(var45)) {
                     this.compileError("Duplicate case label \"" + var45 + "\"", var44.getLocation());
                  }

                  if (var45.hashCode() == var28) {
                     this.load(var42, this.iClassLoader.TYPE_java_lang_String, var3);
                     this.consT(var44, var45);
                     this.invokeMethod(var44, this.iClassLoader.METH_java_lang_String__equals__java_lang_Object);
                     this.ifxx(var42, 1, var8[var41]);
                  }
               }
            }

            this.gotO(var1, var7);
         }
      }

      boolean var22 = true;

      for (int var24 = 0; var24 < var1.sbsgs.size(); var24++) {
         Java.SwitchStatement.SwitchBlockStatementGroup var27 = var1.sbsgs.get(var24);
         var8[var24].set();
         this.codeContext.currentInserter().setStackMap(var4);
         var22 = true;

         for (Java.BlockStatement var37 : var27.blockStatements) {
            if (!var22) {
               this.compileError("Statement is unreachable", var37.getLocation());
               break;
            }

            var22 = this.compile(var37);
         }
      }

      CodeContext.Offset var25 = var1.whereToBreak;
      if (var25 == null) {
         return var22;
      }

      if (!var22) {
         this.codeContext.currentInserter().setStackMap(var25.getStackMap());
      }

      var25.set();
      var1.whereToBreak = null;
      return true;
   }

   private boolean compile2(Java.BreakStatement var1) throws CompileException {
      Java.BreakableStatement var2 = null;
      if (var1.label == null) {
         for (Java.Scope var3 = var1.getEnclosingScope(); var3 instanceof Java.Statement || var3 instanceof Java.CatchClause; var3 = var3.getEnclosingScope()) {
            if (var3 instanceof Java.BreakableStatement && !(var3 instanceof Java.LabeledStatement)) {
               var2 = (Java.BreakableStatement)var3;
               break;
            }
         }

         if (var2 == null) {
            this.compileError("\"break\" statement is not enclosed by a breakable statement", var1.getLocation());
            return false;
         }
      } else {
         for (Java.Scope var5 = var1.getEnclosingScope(); var5 instanceof Java.Statement || var5 instanceof Java.CatchClause; var5 = var5.getEnclosingScope()) {
            if (var5 instanceof Java.LabeledStatement) {
               Java.LabeledStatement var4 = (Java.LabeledStatement)var5;
               if (var4.label.equals(var1.label)) {
                  var2 = var4;
                  break;
               }
            }
         }

         if (var2 == null) {
            this.compileError(
               "Statement \"break " + var1.label + "\" is not enclosed by a breakable statement with label \"" + var1.label + "\"", var1.getLocation()
            );
            return false;
         }
      }

      this.leaveStatements(var1.getEnclosingScope(), var2.getEnclosingScope());
      this.gotO(var1, this.getWhereToBreak(var2));
      return false;
   }

   private boolean compile2(Java.ContinueStatement var1) throws CompileException {
      Java.ContinuableStatement var2 = null;
      if (var1.label == null) {
         for (Java.Scope var3 = var1.getEnclosingScope(); var3 instanceof Java.Statement || var3 instanceof Java.CatchClause; var3 = var3.getEnclosingScope()) {
            if (var3 instanceof Java.ContinuableStatement) {
               var2 = (Java.ContinuableStatement)var3;
               break;
            }
         }

         if (var2 == null) {
            this.compileError("\"continue\" statement is not enclosed by a continuable statement", var1.getLocation());
            return false;
         }
      } else {
         for (Java.Scope var6 = var1.getEnclosingScope(); var6 instanceof Java.Statement || var6 instanceof Java.CatchClause; var6 = var6.getEnclosingScope()) {
            if (var6 instanceof Java.LabeledStatement) {
               Java.LabeledStatement var4 = (Java.LabeledStatement)var6;
               if (var4.label.equals(var1.label)) {
                  Java.Statement var5 = var4.body;

                  while (var5 instanceof Java.LabeledStatement) {
                     var5 = ((Java.LabeledStatement)var5).body;
                  }

                  if (!(var5 instanceof Java.ContinuableStatement)) {
                     this.compileError("Labeled statement is not continuable", var5.getLocation());
                     return false;
                  }

                  var2 = (Java.ContinuableStatement)var5;
                  break;
               }
            }
         }

         if (var2 == null) {
            this.compileError(
               "Statement \"continue " + var1.label + "\" is not enclosed by a continuable statement with label \"" + var1.label + "\"", var1.getLocation()
            );
            return false;
         }
      }

      CodeContext.Offset var7 = var2.whereToContinue;
      if (var7 == null) {
         var7 = var2.whereToContinue = this.getCodeContext().new BasicBlock();
      }

      this.leaveStatements(var1.getEnclosingScope(), var2.getEnclosingScope());
      this.gotO(var1, var7);
      return false;
   }

   private boolean compile2(Java.AssertStatement var1) throws CompileException {
      CodeContext.BasicBlock var2 = this.getCodeContext().new BasicBlock();

      try {
         this.compileBoolean(var1.expression1, var2, true);
         this.neW(var1, this.iClassLoader.TYPE_java_lang_AssertionError);
         this.dup(var1);
         Java.Rvalue[] var3 = var1.expression2 == null ? new Java.Rvalue[0] : new Java.Rvalue[]{var1.expression2};
         this.invokeConstructor(var1, var1, null, this.iClassLoader.TYPE_java_lang_AssertionError, var3);
         this.getCodeContext().popUninitializedVariableOperand();
         this.getCodeContext().pushObjectOperand("Ljava/lang/AssertionError;");
         this.athrow(var1);
      } finally {
         var2.setBasicBlock();
      }

      return true;
   }

   private boolean compile2(Java.EmptyStatement var1) {
      return true;
   }

   private boolean compile2(Java.ExpressionStatement var1) throws CompileException {
      try {
         this.compile(var1.rvalue);
         return true;
      } catch (InternalCompilerException var3) {
         throw new InternalCompilerException(var1.rvalue.getLocation(), null, var3);
      }
   }

   private boolean compile2(Java.FieldDeclaration var1) throws CompileException {
      IClass var2 = this.resolve(var1.getDeclaringType());

      for (Java.VariableDeclarator var6 : var1.variableDeclarators) {
         Java.ArrayInitializerOrRvalue var7 = this.getNonConstantFinalInitializer(var1, var6);
         if (var7 != null) {
            try {
               this.addLineNumberOffset(var6);
               if (!var2.isInterface() && !var1.isStatic()) {
                  this.load(var6, var2, 0);
               }

               IClass var8 = this.getRawType(var1.type);
               this.compile(var7, this.iClassLoader.getArrayIClass(var8, var6.brackets));
               IClass.IField var9 = var2.getDeclaredIField(var6.name);
               assert var9 != null : var1.getDeclaringType() + " has no field " + var6.name;
               this.putfield(var1, var9);
            } catch (InternalCompilerException var10) {
               throw new InternalCompilerException(var7.getLocation(), null, var10);
            }
         }
      }

      return true;
   }

   private boolean compile2(Java.IfStatement var1) throws CompileException {
      Java.BlockStatement var2 = var1.thenStatement;
      Java.BlockStatement var3 = var1.elseStatement != null ? var1.elseStatement : new Java.EmptyStatement(var2.getLocation());
      Object var4 = this.getConstantValue(var1.condition);
      if (var4 instanceof Boolean) {
         this.fakeCompile(var1.condition);
         Java.BlockStatement var19;
         Java.BlockStatement var20;
         if ((Boolean)var4) {
            var19 = var2;
            var20 = var3;
         } else {
            var19 = var3;
            var20 = var2;
         }

         CodeContext.Inserter var21 = this.getCodeContext().newInserter();
         StackMap var22 = this.codeContext.currentInserter().getStackMap();
         boolean var9 = this.compile(var19);
         CodeContext.Offset var10 = this.codeContext.newOffset();
         this.codeContext.currentInserter().setStackMap(var22);
         boolean var11 = this.fakeCompile(var20);
         var10.setStackMap();
         if (var9) {
            return true;
         }

         if (!var11) {
            return false;
         }

         CodeContext.Offset var12 = this.getCodeContext().newBasicBlock();
         this.getCodeContext().pushInserter(var21);

         try {
            this.consT(var1, Boolean.FALSE);
            this.ifxx(var1, 1, var12);
         } finally {
            this.getCodeContext().popInserter();
         }

         return true;
      } else if (this.generatesCode(var2)) {
         if (!this.generatesCode(var3)) {
            CodeContext.BasicBlock var18 = this.getCodeContext().new BasicBlock();
            this.compileBoolean(var1.condition, var18, false);
            this.compile(var2);
            var18.setBasicBlock();
            return true;
         }

         CodeContext.BasicBlock var17 = this.getCodeContext().new BasicBlock();
         CodeContext.BasicBlock var6 = this.getCodeContext().new BasicBlock();
         this.compileBoolean(var1.condition, var17, false);
         boolean var7 = this.compile(var2);
         if (var7) {
            this.gotO(var1, var6);
         }

         var17.setBasicBlock();
         boolean var8 = this.compile(var3);
         if (!var7 && !var8) {
            return false;
         }

         var6.setBasicBlock();
         return var7 || var8;
      } else {
         if (this.generatesCode(var3)) {
            CodeContext.BasicBlock var16 = this.getCodeContext().new BasicBlock();
            this.compileBoolean(var1.condition, var16, true);
            this.compile(var3);
            var16.setBasicBlock();
            return true;
         }

         IType var5 = this.compileGetValue(var1.condition);
         if (var5 != IClass.BOOLEAN) {
            this.compileError("Not a boolean expression", var1.getLocation());
         }

         this.pop(var1, var5);
         return true;
      }
   }

   private boolean compile2(Java.LocalClassDeclarationStatement var1) throws CompileException {
      Java.LocalClassDeclaration var2 = findLocalClassDeclaration(var1, var1.lcd.name);
      if (var2 != null && var2 != var1.lcd) {
         this.compileError("Redeclaration of local class \"" + var1.lcd.name + "\"; previously declared in " + var2.getLocation());
      }

      this.compile(var1.lcd);
      return true;
   }

   @Nullable
   private static Java.LocalClassDeclaration findLocalClassDeclaration(Java.Scope var0, String var1) {
      if (var0 instanceof Java.CompilationUnit) {
         return null;
      }

      while (true) {
         Java.Scope var2 = var0.getEnclosingScope();
         if (var2 instanceof Java.CompilationUnit) {
            return null;
         }

         if (var0 instanceof Java.BlockStatement && (var2 instanceof Java.Block || var2 instanceof Java.FunctionDeclarator)) {
            Java.BlockStatement var3 = (Java.BlockStatement)var0;
            List var4 = var2 instanceof Java.BlockStatement ? ((Java.Block)var2).statements : ((Java.FunctionDeclarator)var2).statements;
            if (var4 != null) {
               for (Java.BlockStatement var6 : var4) {
                  if (var6 instanceof Java.LocalClassDeclarationStatement) {
                     Java.LocalClassDeclarationStatement var7 = (Java.LocalClassDeclarationStatement)var6;
                     if (var7.lcd.name.equals(var1)) {
                        return var7.lcd;
                     }
                  }

                  if (var6 == var3) {
                     break;
                  }
               }
            }
         }

         var0 = var2;
      }
   }

   private boolean compile2(Java.LocalVariableDeclarationStatement var1) throws CompileException {
      for (Java.VariableDeclarator var5 : var1.variableDeclarators) {
         try {
            Java.LocalVariable var6 = this.getLocalVariable(var1, var5);
            var6.setSlot(this.allocateLocalVariableSlot(var6.type, var5.name));
            Java.ArrayInitializerOrRvalue var7 = var5.initializer;
            if (var7 != null) {
               this.compile(var7, var6.type);
               this.store(var1, var6);
            }
         } catch (RuntimeException var8) {
            throw new RuntimeException(var5.getLocation().toString(), var8);
         }
      }

      return true;
   }

   private void compile(final Java.ArrayInitializerOrRvalue var1, final IType var2) throws CompileException {
      var1.accept(new Visitor.ArrayInitializerOrRvalueVisitor<Void, CompileException>() {
         @Nullable
         public Void visitArrayInitializer(Java.ArrayInitializer var1x) throws CompileException {
            UnitCompiler.this.compileGetValue(var1x, var2);
            return null;
         }

         @Nullable
         public Void visitRvalue(Java.Rvalue var1x) throws CompileException {
            UnitCompiler.this.assignmentConversion(var1, UnitCompiler.this.compileGetValue(var1x), var2, UnitCompiler.this.getConstantValue(var1x));
            return null;
         }
      });
   }

   private ClassFile.StackMapTableAttribute.VerificationTypeInfo verificationTypeInfo(@Nullable IType var1) {
      if (var1 == null) {
         return ClassFile.StackMapTableAttribute.NULL_VARIABLE_INFO;
      } else {
         String var2 = rawTypeOf(var1).getDescriptor();
         if ("Z".equals(var2) || "B".equals(var2) || "C".equals(var2) || "I".equals(var2) || "S".equals(var2)) {
            return ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO;
         } else if ("J".equals(var2)) {
            return ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO;
         } else if ("F".equals(var2)) {
            return ClassFile.StackMapTableAttribute.FLOAT_VARIABLE_INFO;
         } else if ("D".equals(var2)) {
            return ClassFile.StackMapTableAttribute.DOUBLE_VARIABLE_INFO;
         } else if (!Descriptor.isClassOrInterfaceReference(var2) && !Descriptor.isArrayReference(var2)) {
            throw new InternalCompilerException("Cannot make VerificationTypeInfo from \"" + var2 + "\"");
         } else {
            return new ClassFile.StackMapTableAttribute.ObjectVariableInfo(this.getCodeContext().getClassFile().addConstantClassInfo(var2), var2);
         }
      }
   }

   public Java.LocalVariable getLocalVariable(Java.LocalVariableDeclarationStatement var1, Java.VariableDeclarator var2) throws CompileException {
      if (var2.localVariable != null) {
         return var2.localVariable;
      }

      Java.Type var3 = var1.type;

      for (int var4 = 0; var4 < var2.brackets; var4++) {
         var3 = new Java.ArrayType(var3);
      }

      return var2.localVariable = new Java.LocalVariable(var1.isFinal(), this.getType(var3));
   }

   private boolean compile2(Java.ReturnStatement var1) throws CompileException {
      Java.FunctionDeclarator var2 = null;
      Java.Scope var3 = var1.getEnclosingScope();

      while (var3 instanceof Java.Statement || var3 instanceof Java.CatchClause) {
         var3 = var3.getEnclosingScope();
      }

      var2 = (Java.FunctionDeclarator)var3;
      Java.Rvalue var7 = var1.returnValue;
      IType var4 = this.getReturnType(var2);
      if (var4 == IClass.VOID) {
         if (var7 != null) {
            this.compileError("Method must not return a value", var1.getLocation());
         }

         this.leaveStatements(var1.getEnclosingScope(), var2);
         this.returN(var1);
         return false;
      } else if (var7 == null) {
         this.compileError("Method must return a value", var1.getLocation());
         return false;
      } else {
         IType var5 = this.compileGetValue(var7);
         this.assignmentConversion(var1, var5, var4, this.getConstantValue(var7));
         this.leaveStatements(var1.getEnclosingScope(), var2);
         this.xreturn(var1, var4);
         return false;
      }
   }

   private boolean compile2(Java.SynchronizedStatement var1) throws CompileException {
      if (!isAssignableFrom(this.iClassLoader.TYPE_java_lang_Object, this.compileGetValue(var1.expression))) {
         this.compileError("Monitor object of \"synchronized\" statement is not a subclass of \"Object\"", var1.getLocation());
      }

      this.getCodeContext().saveLocalVariables();
      boolean var2 = false;

      try {
         var1.monitorLvIndex = this.getCodeContext().allocateLocalVariable((short)1);
         this.dup(var1);
         this.store(var1, this.iClassLoader.TYPE_java_lang_Object, var1.monitorLvIndex);
         this.monitorenter(var1);
         CodeContext.BasicBlock var3 = this.getCodeContext().new BasicBlock();
         CodeContext.Offset var4 = this.getCodeContext().newOffset();
         StackMap var5 = this.codeContext.currentInserter().getStackMap();
         var2 = this.compile(var1.body);
         if (var2) {
            this.gotO(var1, var3);
         }

         StackMap var6 = this.codeContext.currentInserter().getStackMap();

         try {
            this.codeContext.currentInserter().setStackMap(var5);
            this.getCodeContext().pushObjectOperand("Ljava/lang/Throwable;");
            CodeContext.Offset var7 = this.getCodeContext().newBasicBlock();
            this.getCodeContext().addExceptionTableEntry(var4, var7, var7, null);
            this.leave(var1);
            this.athrow(var1);
         } finally {
            this.codeContext.currentInserter().setStackMap(var6);
         }

         if (var2) {
            var3.set();
            this.leave(var1);
         }
      } finally {
         this.getCodeContext().restoreLocalVariables();
      }

      return var2;
   }

   private boolean compile2(Java.ThrowStatement var1) throws CompileException {
      IType var2 = this.compileGetValue(var1.expression);
      this.checkThrownException(var1, var2, var1.getEnclosingScope());
      this.athrow(var1);
      return false;
   }

   private boolean compile2(final Java.TryStatement var1) throws CompileException {
      return this.compileTryCatchFinallyWithResources(var1, var1.resources, new UnitCompiler.Compilable2() {
         @Override
         public boolean compile() throws CompileException {
            return UnitCompiler.this.compile(var1.body);
         }
      }, var1.finallY);
   }

   private boolean compileTryCatchFinallyWithResources(
      final Java.TryStatement var1, List<Java.TryStatement.Resource> var2, final UnitCompiler.Compilable2 var3, @Nullable final Java.Block var4
   ) throws CompileException {
      if (var2.isEmpty()) {
         return this.compileTryCatchFinally(var1, var3, var4);
      }

      Java.TryStatement.Resource var5 = (Java.TryStatement.Resource)var2.get(0);
      final List var6 = var2.subList(1, var2.size());
      Location var7 = var5.getLocation();
      IClass var8 = this.iClassLoader.TYPE_java_lang_Throwable;
      this.getCodeContext().saveLocalVariables();

      try {
         Java.LocalVariable var9 = var5.accept(
            new Visitor.TryStatementResourceVisitor<Java.LocalVariable, CompileException>() {
               @Nullable
               public Java.LocalVariable visitLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1x) throws CompileException {
                  IType var2x = UnitCompiler.this.getType(var1x.type);
                  Java.LocalVariable var3x = UnitCompiler.this.allocateLocalVariable(true, var2x);
                  Java.ArrayInitializerOrRvalue var4x = var1x.variableDeclarator.initializer;
                  assert var4x != null;
                  UnitCompiler.this.compile(var4x, var2x);
                  UnitCompiler.this.store(var1, var3x);
                  return var3x;
               }

               @Nullable
               public Java.LocalVariable visitVariableAccessResource(Java.TryStatement.VariableAccessResource var1x) throws CompileException {
                  if (!UnitCompiler.this.options.contains(JaninoOption.EXPRESSIONS_IN_TRY_WITH_RESOURCES_ALLOWED)
                     && !(var1x.variableAccess instanceof Java.AmbiguousName)
                     && !(var1x.variableAccess instanceof Java.FieldAccessExpression)
                     && !(var1x.variableAccess instanceof Java.SuperclassFieldAccessExpression)) {
                     throw new CompileException(var1x.variableAccess.getClass().getSimpleName() + " rvalue not allowed as a resource", var1x.getLocation());
                  }

                  Java.LocalVariable var2x = UnitCompiler.this.allocateLocalVariable(true, UnitCompiler.this.compileGetValue(var1x.variableAccess));
                  UnitCompiler.this.store(var1, var2x);
                  return var2x;
               }
            }
         );
         assert var9 != null;
         Java.LocalVariable var10 = this.allocateLocalVariable(true, var8);
         this.consT(var1, null);
         this.store(var1, var10);
         Java.CatchParameter var11 = new Java.CatchParameter(var7, false, new Java.Type[]{new Java.SimpleType(var7, var8)}, "___");
         Java.Statement var12 = this.iClassLoader.METH_java_lang_Throwable__addSuppressed == null
            ? new Java.EmptyStatement(var7)
            : new Java.ExpressionStatement(
               new Java.MethodInvocation(
                  var7,
                  new Java.LocalVariableAccess(var7, var10),
                  "addSuppressed",
                  new Java.Rvalue[]{new Java.LocalVariableAccess(var7, this.getLocalVariable(var11))}
               )
            );
         Java.IfStatement var13 = new Java.IfStatement(
            var7,
            new Java.BinaryOperation(var7, new Java.LocalVariableAccess(var7, var9), "!=", new Java.NullLiteral(var7)),
            new Java.IfStatement(
               var7,
               new Java.BinaryOperation(var7, new Java.LocalVariableAccess(var7, var10), "!=", new Java.NullLiteral(var7)),
               new Java.TryStatement(
                  var7,
                  new Java.ExpressionStatement(new Java.MethodInvocation(var7, new Java.LocalVariableAccess(var7, var9), "close", new Java.Rvalue[0])),
                  Collections.singletonList(new Java.CatchClause(var7, var11, var12))
               ),
               new Java.ExpressionStatement(new Java.MethodInvocation(var7, new Java.LocalVariableAccess(var7, var9), "close", new Java.Rvalue[0]))
            )
         );
         var13.setEnclosingScope(var1);
         return this.compileTryCatchFinally(var1, new UnitCompiler.Compilable2() {
            @Override
            public boolean compile() throws CompileException {
               return UnitCompiler.this.compileTryCatchFinallyWithResources(var1, var6, var3, var4);
            }
         }, var13);
      } finally {
         this.getCodeContext().restoreLocalVariables();
      }
   }

   private boolean compileTryCatchFinally(Java.TryStatement var1, UnitCompiler.Compilable2 var2, @Nullable Java.BlockStatement var3) throws CompileException {
      if (var3 == null) {
         CodeContext.Offset var19 = this.getCodeContext().newOffset();
         CodeContext.BasicBlock var20 = this.getCodeContext().new BasicBlock();
         boolean var21 = this.compileTryCatch(var1, var2, var19, var20);
         var20.set();
         return var21;
      }

      CodeContext.BasicBlock var4 = this.getCodeContext().new BasicBlock();
      this.getCodeContext().saveLocalVariables();

      boolean var5;
      try {
         StackMap var6 = this.getCodeContext().currentInserter().getStackMap();
         CodeContext.Offset var7 = this.getCodeContext().newOffset();
         var5 = this.compileTryCatch(var1, var2, var7, var4);
         StackMap var8 = this.getCodeContext().currentInserter().getStackMap();
         this.getCodeContext().saveLocalVariables();

         try {
            this.getCodeContext().currentInserter().setStackMap(var6);
            this.getCodeContext().pushObjectOperand("Ljava/lang/Throwable;");
            CodeContext.Offset var9 = this.getCodeContext().newBasicBlock();
            this.getCodeContext().addExceptionTableEntry(var7, var9, var9, null);
            short var10 = this.getCodeContext().allocateLocalVariable((short)1);
            this.store(var3, this.iClassLoader.TYPE_java_lang_Throwable, var10);
            if (this.compile(var3)) {
               this.load(var3, this.iClassLoader.TYPE_java_lang_Throwable, var10);
               this.athrow(var3);
            }

            this.getCodeContext().currentInserter().setStackMap(var8);
         } finally {
            this.getCodeContext().restoreLocalVariables();
         }
      } finally {
         this.getCodeContext().restoreLocalVariables();
      }

      var4.set();
      if (var5) {
         var5 = this.compile(var3);
      }

      return var5;
   }

   private boolean compileTryCatch(Java.TryStatement var1, UnitCompiler.Compilable2 var2, CodeContext.Offset var3, CodeContext.Offset var4) throws CompileException {
      for (Java.CatchClause var6 : var1.catchClauses) {
         var6.reachable = false;

         for (Java.Type var10 : var6.catchParameter.types) {
            IType var11 = this.getType(var10);
            var6.reachable = var6.reachable
               | (
                  isAssignableFrom(this.iClassLoader.TYPE_java_lang_Error, var11)
                     || isAssignableFrom(var11, this.iClassLoader.TYPE_java_lang_Error)
                     || isAssignableFrom(this.iClassLoader.TYPE_java_lang_RuntimeException, var11)
                     || isAssignableFrom(var11, this.iClassLoader.TYPE_java_lang_RuntimeException)
               );
         }
      }

      StackMap var17 = this.getCodeContext().currentInserter().getStackMap();
      boolean var18 = var2.compile();
      CodeContext.Offset var19 = this.getCodeContext().newOffset();
      StackMap var20 = this.getCodeContext().currentInserter().getStackMap();
      if (var18) {
         this.gotO(var1, var4);
      }

      boolean var21 = false;
      if (var3.offset != var19.offset) {
         for (int var22 = 0; var22 < var1.catchClauses.size(); var22++) {
            this.getCodeContext().currentInserter().setStackMap(var17);
            this.getCodeContext().saveLocalVariables();

            try {
               Java.CatchClause var23 = var1.catchClauses.get(var22);
               if (var23.catchParameter.types.length != 1) {
                  throw compileException(var23, "Multi-type CATCH parameter NYI");
               }

               IClass var12 = this.getRawType(var23.catchParameter.types[0]);
               if (!var23.reachable) {
                  this.compileError("Catch clause is unreachable", var23.getLocation());
               }

               this.getCodeContext().pushObjectOperand(var12.getDescriptor());
               Java.LocalVariableSlot var13 = this.allocateLocalVariableSlot(var12, var23.catchParameter.name);
               this.getLocalVariable(var23.catchParameter).setSlot(var13);
               this.getCodeContext().addExceptionTableEntry(var3, var19, this.getCodeContext().newBasicBlock(), var12.getDescriptor());
               this.store(var23, var12, var13.getSlotIndex());
               if (this.compile(var23.body) && (var1.finallY == null || this.compile(var1.finallY))) {
                  var21 = true;
                  this.gotO(var23, var4);
                  var4.setStackMap();
               }
            } finally {
               this.getCodeContext().restoreLocalVariables();
            }
         }
      }

      this.getCodeContext().currentInserter().setStackMap(var20);
      return var18 | var21;
   }

   private void compile(Java.FunctionDeclarator var1, ClassFile var2) throws CompileException {
      try {
         this.compile2(var1, var2);
      } catch (ClassFile.ClassFileException var4) {
         throw new ClassFile.ClassFileException("Compiling \"" + var1 + "\": " + var4.getMessage(), var4);
      } catch (RuntimeException var5) {
         throw new InternalCompilerException(var1.getLocation(), "Compiling \"" + var1 + "\"", var5);
      }
   }

   private void compile2(Java.FunctionDeclarator var1, ClassFile var2) throws CompileException {
      if (this.getTargetVersion() < 8 && var1 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var1).isDefault()) {
         this.compileError(
            "Default interface methods only available for target version 8+. Either use \"setTargetVersion(8)\", or \"-DdefaultTargetVersion=8\".",
            var1.getLocation()
         );
      }

      ClassFile.MethodInfo var3;
      if (var1.getAccess() == Access.PRIVATE) {
         if (var1 instanceof Java.MethodDeclarator
            && !((Java.MethodDeclarator)var1).isStatic()
            && !(var1.getDeclaringType() instanceof Java.InterfaceDeclaration)) {
            short var19 = changeAccessibility(this.accessFlags(var1.getModifiers()), (short)0);
            var19 = (short)(var19 | 8);
            var3 = addMethodInfo(
               var1,
               var2,
               var19,
               var1.name + '$',
               this.toIMethod((Java.MethodDeclarator)var1).getDescriptor().prependParameter(this.resolve(var1.getDeclaringType()).getDescriptor())
            );
         } else {
            short var4 = this.accessFlags(var1.getModifiers());
            if (!(var1.getDeclaringType() instanceof Java.InterfaceDeclaration)) {
               var4 = changeAccessibility(var4, (short)0);
            }

            if (var1.formalParameters.variableArity) {
               var4 = (short)(var4 | 128);
            }

            var3 = addMethodInfo(var1, var2, var4, var1.name, this.toIInvocable(var1).getDescriptor());
         }
      } else {
         short var21 = this.accessFlags(var1.getModifiers());
         if (var1.formalParameters.variableArity) {
            var21 = (short)(var21 | 128);
         }

         if (var1.getDeclaringType() instanceof Java.InterfaceDeclaration) {
            var21 = (short)(var21 | 1);
            if (Mod.isStatic(var21) && !"<clinit>".equals(var1.name)) {
               if (this.getTargetVersion() < 8) {
                  this.compileError("Static interface methods only available for target version 8+", var1.getLocation());
               }
            } else if (var1 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var1).isDefault()) {
               if (this.getTargetVersion() < 8) {
                  this.compileError("Default methods only available for target version 8+", var1.getLocation());
               }
            } else {
               var21 = (short)(var21 | 1024);
            }
         }

         var3 = addMethodInfo(var1, var2, var21, var1.name, this.toIInvocable(var1).getDescriptor());
      }

      this.compileAnnotations(var1.getAnnotations(), var3, var2);
      if (var1.thrownExceptions.length > 0) {
         short var22 = var2.addConstantUtf8Info("Exceptions");
         ArrayList var5 = new ArrayList();

         for (int var6 = 0; var6 < var1.thrownExceptions.length; var6++) {
            Java.Type var7 = var1.thrownExceptions[var6];
            if (var7 instanceof Java.ReferenceType) {
               Java.ReferenceType var8 = (Java.ReferenceType)var7;
               if (var8.identifiers.length == 1 && LOOKS_LIKE_TYPE_PARAMETER.matcher(var8.identifiers[0]).matches()) {
                  continue;
               }
            }

            var5.add(var2.addConstantClassInfo(this.getRawType(var7).getDescriptor()));
         }

         short[] var27 = new short[var5.size()];

         for (int var34 = 0; var34 < var5.size(); var34++) {
            var27[var34] = (Short)var5.get(var34);
         }

         var3.addAttribute(new ClassFile.ExceptionsAttribute(var22, var27));
      }

      if (var1.hasDeprecatedDocTag()) {
         var3.addAttribute(new ClassFile.DeprecatedAttribute(var2.addConstantUtf8Info("Deprecated")));
      }

      if (var1 instanceof Java.MethodDeclarator) {
         Java.ElementValue var23 = ((Java.MethodDeclarator)var1).defaultValue;
         if (var23 != null) {
            var3.addAttribute(
               new ClassFile.AnnotationDefaultAttribute(
                  var2.addConstantUtf8Info("AnnotationDefault"), this.compileElementValue(var23, var2, var1.type instanceof Java.ArrayType)
               )
            );
         }
      }

      if (var1.getDeclaringType() instanceof Java.InterfaceDeclaration) {
         Java.MethodDeclarator var24 = (Java.MethodDeclarator)var1;
         if (var24.getAccess() == Access.PRIVATE && this.getTargetVersion() < 9) {
            this.compileError("Private interface methods only available for target version 9+", var1.getLocation());
            return;
         }

         if (var24.isStrictfp() && !var24.isDefault() && !var24.isStatic()) {
            this.compileError("Modifier strictfp only allowed for interface default methods and static interface methods", var1.getLocation());
            return;
         }
      }

      if (var1.getDeclaringType() instanceof Java.InterfaceDeclaration
            && !((Java.MethodDeclarator)var1).isStatic()
            && ((Java.MethodDeclarator)var1).getAccess() != Access.PRIVATE
         || var1 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var1).isAbstract()
         || var1 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var1).isNative()) {
         if (!((Java.MethodDeclarator)var1).isDefault()) {
            if (var1.statements != null) {
               this.compileError("Method must not declare a body", var1.getLocation());
            }

            return;
         }

         if (!(var1.getDeclaringType() instanceof Java.InterfaceDeclaration)) {
            this.compileError("Only interface method declarations may have the \"default\" modifier", var1.getLocation());
         } else if (((Java.MethodDeclarator)var1).isStatic()) {
            this.compileError("Static interface method declarations must not have the \"default\" modifier", var1.getLocation());
         } else if (var1.statements == null) {
            this.compileError("Default method declarations must have a body", var1.getLocation());
         }
      }

      CodeContext var25 = new CodeContext(var3.getClassFile());
      CodeContext var26 = this.replaceCodeContext(var25);

      try {
         this.getCodeContext().saveLocalVariables();
         if (var1 instanceof Java.MethodDeclarator) {
            Java.MethodDeclarator var28 = (Java.MethodDeclarator)var1;
            if (!var28.isStatic()) {
               this.allocateLocalVariableSlotAndMarkAsInitialized(this.resolve(var1.getDeclaringType()), "this");
            }
         }

         if (var1 instanceof Java.ConstructorDeclarator) {
            IClass var29 = this.resolve(var1.getDeclaringType());
            Java.LocalVariableSlot var35 = this.getCodeContext().allocateLocalVariable((short)1, "this", var29);
            this.updateLocalVariableInCurrentStackMap(var35.getSlotIndex(), ClassFile.StackMapTableAttribute.UNINITIALIZED_THIS_VARIABLE_INFO);
            Java.ConstructorDeclarator var30 = (Java.ConstructorDeclarator)var1;
            if (var1.getDeclaringType() instanceof Java.EnumDeclaration) {
               Java.LocalVariable var36 = this.allocateLocalVariableAndMarkAsInitialized(true, this.iClassLoader.TYPE_java_lang_String);
               var30.syntheticParameters.put("$name", var36);
               Java.LocalVariable var39 = this.allocateLocalVariableAndMarkAsInitialized(true, IClass.INT);
               var30.syntheticParameters.put("$ordinal", var39);
            }

            for (IClass.IField var40 : var30.getDeclaringClass().syntheticFields.values()) {
               Java.LocalVariable var9 = this.allocateLocalVariableAndMarkAsInitialized(true, var40.getType());
               var30.syntheticParameters.put(var40.getName(), var9);
            }
         }

         this.buildLocalVariableMap(var1);
         this.codeContext.newOffset();
         if (var1 instanceof Java.ConstructorDeclarator) {
            Java.ConstructorDeclarator var31 = (Java.ConstructorDeclarator)var1;
            Java.ConstructorInvocation var38 = var31.constructorInvocation;
            if (var38 != null) {
               if (var38 instanceof Java.SuperConstructorInvocation) {
                  this.assignSyntheticParametersToSyntheticFields(var31);
               }

               this.compile(var38);
               this.updateLocalVariableInCurrentStackMap((short)0, this.verificationTypeInfo(this.resolve(var1.getDeclaringType())));
               if (var38 instanceof Java.SuperConstructorInvocation) {
                  this.initializeInstanceVariablesAndInvokeInstanceInitializers(var31);
               }
            } else {
               IClass var41 = this.resolve(var31.getDeclaringClass()).getSuperclass();
               if (var41 == null) {
                  throw new CompileException("\"" + var31 + "\" has no superclass", var31.getLocation());
               }

               IClass var42 = var41.getOuterIClass();
               Java.QualifiedThisReference var10 = null;
               if (var42 != null) {
                  var10 = new Java.QualifiedThisReference(var31.getLocation(), new Java.SimpleType(var31.getLocation(), var42));
               }

               this.assignSyntheticParametersToSyntheticFields(var31);
               Java.Rvalue[] var11;
               if (var1.getDeclaringType() instanceof Java.EnumDeclaration) {
                  Java.LocalVariableAccess var12 = new Java.LocalVariableAccess(var31.getLocation(), var31.syntheticParameters.get("$name"));
                  assert var12 != null;
                  Java.LocalVariableAccess var13 = new Java.LocalVariableAccess(var31.getLocation(), var31.syntheticParameters.get("$ordinal"));
                  assert var13 != null;
                  var11 = new Java.Rvalue[]{var12, var13};
               } else {
                  var11 = new Java.Rvalue[0];
               }

               Java.SuperConstructorInvocation var43 = new Java.SuperConstructorInvocation(var31.getLocation(), var10, var11);
               var43.setEnclosingScope(var1);
               this.compile(var43);
               this.updateLocalVariableInCurrentStackMap((short)0, this.verificationTypeInfo(this.resolve(var1.getDeclaringType())));
               this.initializeInstanceVariablesAndInvokeInstanceInitializers(var31);
            }
         }

         List var32 = var1.statements;
         if (var32 == null) {
            this.compileError("Method must have a body", var1.getLocation());
            return;
         }

         if (this.compileStatements(var32)) {
            if (this.getReturnType(var1) != IClass.VOID) {
               this.compileError("Method must return a value", var1.getLocation());
            }

            this.returN(var1);
         }
      } finally {
         this.getCodeContext().restoreLocalVariables();
         this.replaceCodeContext(var26);
      }

      if (this.compileErrorCount <= 0) {
         var25.fixUpAndRelocate();
         if (this.debugVars) {
            makeLocalVariableNames(var25, var3);
         }

         boolean var33 = var1.accept(new Visitor.FunctionDeclaratorVisitor<Boolean, RuntimeException>() {
            @Nullable
            public Boolean visitConstructorDeclarator(Java.ConstructorDeclarator var1) {
               return true;
            }

            @Nullable
            public Boolean visitMethodDeclarator(Java.MethodDeclarator var1) {
               return !var1.isStatic();
            }
         });

         try {
            var3.addAttribute(
               var25.newCodeAttribute(
                  (var33 ? 1 : 0)
                     + (var1 instanceof Java.ConstructorDeclarator ? ((Java.ConstructorDeclarator)var1).syntheticParameters.size() : 0)
                     + var1.formalParameters.parameters.length,
                  this.debugLines,
                  this.debugVars
               )
            );
         } catch (Error var17) {
            throw new InternalCompilerException(var1.getLocation(), null, var17);
         }
      }
   }

   private static ClassFile.MethodInfo addMethodInfo(Java.Locatable var0, ClassFile var1, short var2, String var3, MethodDescriptor var4) throws CompileException {
      ClassFile.MethodInfo var5 = var1.addMethodInfo(var2, var3, var4);

      for (ClassFile.MethodInfo var7 : var1.methodInfos) {
         if (var7 != var5 && var5.getName().equals(var7.getName()) && var5.getDescriptor().contentEquals(var7.getDescriptor())) {
            throw new CompileException("Redeclaration of \"" + var0 + "\" with same signature", var0.getLocation());
         }
      }

      return var5;
   }

   public int getTargetVersion() {
      if (this.targetVersion == -1) {
         this.targetVersion = getDefaultTargetVersion();
      }

      return this.targetVersion;
   }

   public static int getDefaultTargetVersion() {
      return defaultTargetVersion != -1 ? defaultTargetVersion : 6;
   }

   private static void makeLocalVariableNames(CodeContext var0, ClassFile.MethodInfo var1) {
      ClassFile var2 = var1.getClassFile();
      var2.addConstantUtf8Info("LocalVariableTable");

      for (Java.LocalVariableSlot var4 : var0.getAllLocalVars()) {
         String var5 = var4.getName();
         if (var5 != null) {
            String var6 = rawTypeOf(var4.getType()).getDescriptor();
            var2.addConstantUtf8Info(var6);
            var2.addConstantUtf8Info(var5);
         }
      }
   }

   private void buildLocalVariableMap(Java.FunctionDeclarator var1) throws CompileException {
      Map var2 = new HashMap();

      for (int var3 = 0; var3 < var1.formalParameters.parameters.length; var3++) {
         Java.FunctionDeclarator.FormalParameter var4 = var1.formalParameters.parameters[var3];
         Java.LocalVariable var5 = this.getLocalVariable(var4, var3 == var1.formalParameters.parameters.length - 1 && var1.formalParameters.variableArity);
         var5.setSlot(this.allocateLocalVariableSlotAndMarkAsInitialized(var5.type, var4.name));
         if (var2.put(var4.name, var5) != null) {
            this.compileError("Redefinition of parameter \"" + var4.name + "\"", var1.getLocation());
         }
      }

      var1.localVariables = var2;
      if (var1 instanceof Java.ConstructorDeclarator) {
         Java.ConstructorDeclarator var6 = (Java.ConstructorDeclarator)var1;
         Java.ConstructorInvocation var8 = var6.constructorInvocation;
         if (var8 != null) {
            buildLocalVariableMap(var8, var2);
         }
      }

      if (var1.statements != null) {
         for (Java.BlockStatement var9 : var1.statements) {
            var2 = this.buildLocalVariableMap(var9, var2);
         }
      }
   }

   private Java.LocalVariableSlot allocateLocalVariableSlot(IType var1, @Nullable String var2) {
      return this.getCodeContext().allocateLocalVariable(Descriptor.size(rawTypeOf(var1).getDescriptor()), var2, var1);
   }

   private Java.LocalVariableSlot allocateLocalVariableSlotAndMarkAsInitialized(IType var1, @Nullable String var2) {
      Java.LocalVariableSlot var3 = this.allocateLocalVariableSlot(var1, var2);
      this.updateLocalVariableInCurrentStackMap(var3.getSlotIndex(), this.verificationTypeInfo(var1));
      return var3;
   }

   private Map<String, Java.LocalVariable> buildLocalVariableMap(Java.BlockStatement var1, final Map<String, Java.LocalVariable> var2) throws CompileException {
      Map var3 = var1.accept(new Visitor.BlockStatementVisitor<Map<String, Java.LocalVariable>, CompileException>() {
         public Map<String, Java.LocalVariable> visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitBreakStatement(Java.BreakStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitContinueStatement(Java.ContinueStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitAssertStatement(Java.AssertStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitEmptyStatement(Java.EmptyStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitExpressionStatement(Java.ExpressionStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitFieldDeclaration(Java.FieldDeclaration var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitReturnStatement(Java.ReturnStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitThrowStatement(Java.ThrowStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) {
            UnitCompiler.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitBlock(Java.Block var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitDoStatement(Java.DoStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitForStatement(Java.ForStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitForEachStatement(Java.ForEachStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitIfStatement(Java.IfStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitInitializer(Java.Initializer var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitSwitchStatement(Java.SwitchStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitSynchronizedStatement(Java.SynchronizedStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitTryStatement(Java.TryStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitWhileStatement(Java.WhileStatement var1) throws CompileException {
            UnitCompiler.this.buildLocalVariableMap(var1, var2);
            return var2;
         }

         public Map<String, Java.LocalVariable> visitLabeledStatement(Java.LabeledStatement var1) throws CompileException {
            return UnitCompiler.this.buildLocalVariableMap(var1, var2);
         }

         public Map<String, Java.LocalVariable> visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws CompileException {
            return UnitCompiler.this.buildLocalVariableMap(var1, var2);
         }
      });
      assert var3 != null;
      return var3;
   }

   private static Map<String, Java.LocalVariable> buildLocalVariableMap(Java.Statement var0, Map<String, Java.LocalVariable> var1) {
      return var0.localVariables = var1;
   }

   private static Map<String, Java.LocalVariable> buildLocalVariableMap(Java.ConstructorInvocation var0, Map<String, Java.LocalVariable> var1) {
      return var0.localVariables = var1;
   }

   private void buildLocalVariableMap(Java.Block var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;

      for (Java.BlockStatement var4 : var1.statements) {
         var2 = this.buildLocalVariableMap(var4, var2);
      }
   }

   private void buildLocalVariableMap(Java.DoStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;
      this.buildLocalVariableMap(var1.body, var2);
   }

   private void buildLocalVariableMap(Java.ForStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      Map var3 = var2;
      if (var1.init != null) {
         var3 = this.buildLocalVariableMap(var1.init, var2);
      }

      var1.localVariables = var3;
      this.buildLocalVariableMap(var1.body, var3);
   }

   private void buildLocalVariableMap(Java.ForEachStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      HashMap var3 = new HashMap();
      var3.putAll(var2);
      Java.LocalVariable var4 = this.getLocalVariable(var1.currentElement, false);
      var3.put(var1.currentElement.name, var4);
      var1.localVariables = var3;
      this.buildLocalVariableMap(var1.body, var3);
   }

   private void buildLocalVariableMap(Java.IfStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;
      this.buildLocalVariableMap(var1.thenStatement, var2);
      if (var1.elseStatement != null) {
         this.buildLocalVariableMap(var1.elseStatement, var2);
      }
   }

   private void buildLocalVariableMap(Java.Initializer var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      this.buildLocalVariableMap(var1.block, var2);
   }

   private void buildLocalVariableMap(Java.SwitchStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;
      Map var3 = var2;

      for (Java.SwitchStatement.SwitchBlockStatementGroup var5 : var1.sbsgs) {
         for (Java.BlockStatement var7 : var5.blockStatements) {
            var3 = this.buildLocalVariableMap(var7, var3);
         }
      }
   }

   private void buildLocalVariableMap(Java.SynchronizedStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;
      this.buildLocalVariableMap(var1.body, var2);
   }

   private void buildLocalVariableMap(Java.TryStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;
      this.buildLocalVariableMap(var1.body, var2);

      for (Java.CatchClause var4 : var1.catchClauses) {
         this.buildLocalVariableMap(var4, var2);
      }

      if (var1.finallY != null) {
         this.buildLocalVariableMap(var1.finallY, var2);
      }
   }

   private void buildLocalVariableMap(Java.WhileStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;
      this.buildLocalVariableMap(var1.body, var2);
   }

   private Map<String, Java.LocalVariable> buildLocalVariableMap(Java.LabeledStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      var1.localVariables = var2;
      return this.buildLocalVariableMap((Java.BlockStatement)var1.body, var2);
   }

   private Map<String, Java.LocalVariable> buildLocalVariableMap(Java.LocalVariableDeclarationStatement var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      HashMap var3 = new HashMap();
      var3.putAll(var2);

      for (Java.VariableDeclarator var7 : var1.variableDeclarators) {
         Java.LocalVariable var8 = this.getLocalVariable(var1, var7);
         if (var3.put(var7.name, var8) != null) {
            this.compileError("Redefinition of local variable \"" + var7.name + "\" ", var7.getLocation());
         }
      }

      var1.localVariables = var3;
      return var3;
   }

   protected void buildLocalVariableMap(Java.CatchClause var1, Map<String, Java.LocalVariable> var2) throws CompileException {
      HashMap var3 = new HashMap();
      var3.putAll(var2);
      Java.LocalVariable var4 = this.getLocalVariable(var1.catchParameter);
      var3.put(var1.catchParameter.name, var4);
      this.buildLocalVariableMap(var1.body, var3);
   }

   public Java.LocalVariable getLocalVariable(Java.FunctionDeclarator.FormalParameter var1) throws CompileException {
      return this.getLocalVariable(var1, false);
   }

   public Java.LocalVariable getLocalVariable(Java.FunctionDeclarator.FormalParameter var1, boolean var2) throws CompileException {
      if (var1.localVariable != null) {
         return var1.localVariable;
      }

      assert var1.type != null;
      IType var3 = this.getType(var1.type);
      if (var2) {
         var3 = this.iClassLoader.getArrayIClass(rawTypeOf(var3));
      }

      return var1.localVariable = new Java.LocalVariable(var1.isFinal(), var3);
   }

   public Java.LocalVariable getLocalVariable(Java.CatchParameter var1) throws CompileException {
      if (var1.localVariable != null) {
         return var1.localVariable;
      }

      if (var1.types.length != 1) {
         throw compileException(var1, "Multi-type CATCH parameters NYI");
      }

      IType var2 = this.getType(var1.types[0]);
      return var1.localVariable = new Java.LocalVariable(var1.finaL, var2);
   }

   private void fakeCompile(Java.Rvalue var1) throws CompileException {
      CodeContext.Offset var2 = this.getCodeContext().newOffset();
      StackMap var3 = this.getCodeContext().currentInserter().getStackMap();
      this.compileContext(var1);
      this.compileGet(var1);
      CodeContext.Offset var4 = this.getCodeContext().newOffset();
      this.getCodeContext().removeCode(var2, var4.next);
      this.getCodeContext().currentInserter().setStackMap(var3);
   }

   private void compile(Java.Rvalue var1) throws CompileException {
      var1.accept(new Visitor.RvalueVisitor<Void, CompileException>() {
         @Nullable
         public Void visitLvalue(Java.Lvalue var1) throws CompileException {
            var1.accept(new Visitor.LvalueVisitor<Void, CompileException>() {
               @Nullable
               public Void visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
                  UnitCompiler.this.compile2(var1);
                  return null;
               }

               @Nullable
               public Void visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
                  UnitCompiler.this.compile2(var1);
                  return null;
               }

               @Nullable
               public Void visitFieldAccess(Java.FieldAccess var1) throws CompileException {
                  UnitCompiler.this.compile2(var1);
                  return null;
               }

               @Nullable
               public Void visitFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
                  UnitCompiler.this.compile2(var1);
                  return null;
               }

               @Nullable
               public Void visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
                  UnitCompiler.this.compile2(var1);
                  return null;
               }

               @Nullable
               public Void visitLocalVariableAccess(Java.LocalVariableAccess var1) throws CompileException {
                  UnitCompiler.this.compile2(var1);
                  return null;
               }

               @Nullable
               public Void visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
                  UnitCompiler.this.compile2(var1);
                  return null;
               }
            });
            return null;
         }

         @Nullable
         public Void visitArrayLength(Java.ArrayLength var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitAssignment(Java.Assignment var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitUnaryOperation(Java.UnaryOperation var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitBinaryOperation(Java.BinaryOperation var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitCast(Java.Cast var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitClassLiteral(Java.ClassLiteral var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitConditionalExpression(Java.ConditionalExpression var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitCrement(Java.Crement var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitInstanceof(Java.Instanceof var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitMethodInvocation(Java.MethodInvocation var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitIntegerLiteral(Java.IntegerLiteral var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitFloatingPointLiteral(Java.FloatingPointLiteral var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitBooleanLiteral(Java.BooleanLiteral var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitCharacterLiteral(Java.CharacterLiteral var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitStringLiteral(Java.StringLiteral var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitTextBlock(Java.TextBlock var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitNullLiteral(Java.NullLiteral var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitSimpleConstant(Java.SimpleConstant var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitNewArray(Java.NewArray var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitNewInitializedArray(Java.NewInitializedArray var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitNewClassInstance(Java.NewClassInstance var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitParameterAccess(Java.ParameterAccess var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitQualifiedThisReference(Java.QualifiedThisReference var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitThisReference(Java.ThisReference var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitLambdaExpression(Java.LambdaExpression var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitMethodReference(Java.MethodReference var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }

         @Nullable
         public Void visitArrayCreationReference(Java.ArrayCreationReference var1) throws CompileException {
            UnitCompiler.this.compile2(var1);
            return null;
         }
      });
   }

   private void compile2(Java.Rvalue var1) throws CompileException {
      this.pop(var1, this.compileGetValue(var1));
   }

   private void compile2(Java.Assignment var1) throws CompileException {
      if (var1.operator == "=") {
         this.compileContext(var1.lhs);
         this.assignmentConversion(var1, this.compileGetValue(var1.rhs), this.getType(var1.lhs), this.getConstantValue(var1.rhs));
         this.compileSet(var1.lhs);
      } else {
         int var2 = this.compileContext(var1.lhs);
         this.dupn(var1.lhs, var2);
         IType var3 = this.compileGet(var1.lhs);
         IType var4 = this.compileArithmeticBinaryOperation(var1, var3, var1.operator.substring(0, var1.operator.length() - 1).intern(), var1.rhs);
         if (!this.tryIdentityConversion(var4, var3) && !this.tryNarrowingPrimitiveConversion(var1, var4, var3) && !this.tryBoxingConversion(var1, var4, var3)) {
            this.compileError("Operand types unsuitable for \"" + var1.operator + "\"", var1.getLocation());
         }

         this.compileSet(var1.lhs);
      }
   }

   private void compile2(Java.Crement var1) throws CompileException {
      Java.LocalVariable var2 = this.isIntLv(var1);
      if (var2 != null) {
         this.iinc(var1, var2, var1.operator);
      } else {
         int var5 = this.compileContext(var1.operand);
         this.dupn(var1, var5);
         IType var3 = this.compileGet(var1.operand);
         IClass var4 = this.unaryNumericPromotion(var1, var3);
         this.consT(var1, var4, 1);
         if (var1.operator == "++") {
            this.add(var1);
         } else if (var1.operator == "--") {
            this.sub(var1);
         } else {
            this.compileError("Unexpected operator \"" + var1.operator + "\"", var1.getLocation());
         }

         this.reverseUnaryNumericPromotion(var1, var4, var3);
         this.compileSet(var1.operand);
      }
   }

   private void compile2(Java.ParenthesizedExpression var1) throws CompileException {
      this.compile(var1.value);
   }

   private boolean compile2(Java.AlternateConstructorInvocation var1) throws CompileException {
      Java.ConstructorDeclarator var2 = (Java.ConstructorDeclarator)var1.getEnclosingScope();
      IClass var3 = this.resolve(var2.getDeclaringClass());
      this.load(var1, var3, 0);
      if (var3.getOuterIClass() != null) {
         this.load(var1, var3.getOuterIClass(), 1);
      }

      this.invokeConstructor(var1, var2, (Java.Rvalue)null, var3, var1.arguments);
      return true;
   }

   private boolean compile2(Java.SuperConstructorInvocation var1) throws CompileException {
      Java.ConstructorDeclarator var2 = (Java.ConstructorDeclarator)var1.getEnclosingScope();
      Java.AbstractClassDeclaration var3 = var2.getDeclaringClass();
      IClass var4 = this.resolve(var3);
      IClass var5 = var4.getSuperclass();
      this.load(var1, var4, 0);
      if (var5 == null) {
         throw new CompileException("Class has no superclass", var1.getLocation());
      }

      Java.Rvalue var6;
      if (var1.qualification != null) {
         var6 = var1.qualification;
      } else {
         IClass var7 = var5.getOuterIClass();
         if (var7 == null) {
            var6 = null;
         } else {
            var6 = new Java.QualifiedThisReference(var1.getLocation(), new Java.SimpleType(var1.getLocation(), var7));
            var6.setEnclosingScope(var1);
         }
      }

      this.invokeConstructor(var1, var2, var6, var5, var1.arguments);
      return true;
   }

   private void compileBoolean(Java.Rvalue var1, final CodeContext.Offset var2, final boolean var3) throws CompileException {
      var1.accept(new Visitor.RvalueVisitor<Void, CompileException>() {
         @Nullable
         public Void visitLvalue(Java.Lvalue var1) throws CompileException {
            var1.accept(new Visitor.LvalueVisitor<Void, CompileException>() {
               @Nullable
               public Void visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
                  UnitCompiler.this.compileBoolean2(var1, var2, var3);
                  return null;
               }

               @Nullable
               public Void visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
                  UnitCompiler.this.compileBoolean2(var1, var2, var3);
                  return null;
               }

               @Nullable
               public Void visitFieldAccess(Java.FieldAccess var1) throws CompileException {
                  UnitCompiler.this.compileBoolean2(var1, var2, var3);
                  return null;
               }

               @Nullable
               public Void visitFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
                  UnitCompiler.this.compileBoolean2(var1, var2, var3);
                  return null;
               }

               @Nullable
               public Void visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
                  UnitCompiler.this.compileBoolean2(var1, var2, var3);
                  return null;
               }

               @Nullable
               public Void visitLocalVariableAccess(Java.LocalVariableAccess var1) throws CompileException {
                  UnitCompiler.this.compileBoolean2(var1, var2, var3);
                  return null;
               }

               @Nullable
               public Void visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
                  UnitCompiler.this.compileBoolean2(var1, var2, var3);
                  return null;
               }
            });
            return null;
         }

         @Nullable
         public Void visitArrayLength(Java.ArrayLength var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitAssignment(Java.Assignment var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitUnaryOperation(Java.UnaryOperation var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitBinaryOperation(Java.BinaryOperation var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitCast(Java.Cast var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitClassLiteral(Java.ClassLiteral var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitConditionalExpression(Java.ConditionalExpression var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitCrement(Java.Crement var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitInstanceof(Java.Instanceof var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitMethodInvocation(Java.MethodInvocation var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitIntegerLiteral(Java.IntegerLiteral var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitFloatingPointLiteral(Java.FloatingPointLiteral var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitBooleanLiteral(Java.BooleanLiteral var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitCharacterLiteral(Java.CharacterLiteral var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitStringLiteral(Java.StringLiteral var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitTextBlock(Java.TextBlock var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitNullLiteral(Java.NullLiteral var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitSimpleConstant(Java.SimpleConstant var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitNewArray(Java.NewArray var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitNewInitializedArray(Java.NewInitializedArray var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitNewClassInstance(Java.NewClassInstance var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitParameterAccess(Java.ParameterAccess var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitQualifiedThisReference(Java.QualifiedThisReference var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitThisReference(Java.ThisReference var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitLambdaExpression(Java.LambdaExpression var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitMethodReference(Java.MethodReference var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }

         @Nullable
         public Void visitArrayCreationReference(Java.ArrayCreationReference var1) throws CompileException {
            UnitCompiler.this.compileBoolean2(var1, var2, var3);
            return null;
         }
      });
   }

   private void compileBoolean2(Java.Rvalue var1, CodeContext.Offset var2, boolean var3) throws CompileException {
      IType var4 = this.compileGetValue(var1);
      IClassLoader var5 = this.iClassLoader;
      if (var4 == var5.TYPE_java_lang_Boolean) {
         this.unboxingConversion(var1, var5.TYPE_java_lang_Boolean, IClass.BOOLEAN);
      } else if (var4 != IClass.BOOLEAN) {
         this.compileError("Not a boolean expression", var1.getLocation());
      }

      this.ifxx(var1, var3 ? 1 : 0, var2);
   }

   private void compileBoolean2(Java.UnaryOperation var1, CodeContext.Offset var2, boolean var3) throws CompileException {
      if (var1.operator == "!") {
         this.compileBoolean(var1.operand, var2, !var3);
      } else {
         this.compileError("Boolean expression expected", var1.getLocation());
      }
   }

   private void compileBoolean2(Java.BinaryOperation var1, CodeContext.Offset var2, boolean var3) throws CompileException {
      if (var1.operator == "|" || var1.operator == "^" || var1.operator == "&") {
         this.compileBoolean2((Java.Rvalue)var1, var2, var3);
      } else if (var1.operator != "||" && var1.operator != "&&") {
         int var8 = var1.operator == "=="
            ? 0
            : (
               var1.operator == "!="
                  ? 1
                  : (var1.operator == "<" ? 2 : (var1.operator == ">=" ? 3 : (var1.operator == ">" ? 4 : (var1.operator == "<=" ? 5 : Integer.MIN_VALUE))))
            );
         if (var8 != Integer.MIN_VALUE) {
            boolean var9 = this.getConstantValue(var1.lhs) == null;
            boolean var11 = this.getConstantValue(var1.rhs) == null;
            if (var9 || var11) {
               if (var1.operator != "==" && var1.operator != "!=") {
                  this.compileError("Operator \"" + var1.operator + "\" not allowed on operand \"null\"", var1.getLocation());
               }

               if (!var9) {
                  IType var14 = this.compileGetValue(var1.lhs);
                  if (rawTypeOf(var14).isPrimitive()) {
                     this.compileError("Cannot compare primitive type \"" + var14.toString() + "\" with \"null\"", var1.getLocation());
                  }
               } else if (!var11) {
                  IType var15 = this.compileGetValue(var1.rhs);
                  if (rawTypeOf(var15).isPrimitive()) {
                     this.compileError("Cannot compare \"null\" with primitive type \"" + var15.toString() + "\"", var1.getLocation());
                  }
               } else {
                  this.consT(var1, null);
               }

               switch (!var3 ? var8 ^ 1 : var8) {
                  case 0:
                     this.ifnull(var1, var2);
                     break;
                  case 1:
                     this.ifnonnull(var1, var2);
                     break;
                  default:
                     throw new AssertionError(var8);
               }

               return;
            }

            IType var10 = this.compileGetValue(var1.lhs);
            IType var12 = this.getType(var1.rhs);
            if (rawTypeOf(this.getUnboxedType(var10)).isPrimitiveNumeric()
               && rawTypeOf(this.getUnboxedType(var12)).isPrimitiveNumeric()
               && (var1.operator != "==" && var1.operator != "!=" || rawTypeOf(var10).isPrimitive() || rawTypeOf(var12).isPrimitive())) {
               IClass var13 = this.binaryNumericPromotionType(var1, this.getUnboxedType(var10), this.getUnboxedType(var12));
               this.numericPromotion(var1.lhs, this.convertToPrimitiveNumericType(var1.lhs, var10), var13);
               this.compileGetValue(var1.rhs);
               this.numericPromotion(var1.rhs, this.convertToPrimitiveNumericType(var1.rhs, var12), var13);
               this.ifNumeric(var1, var8, var2, var3);
               return;
            }

            if (var10 == IClass.BOOLEAN && this.getUnboxedType(var12) == IClass.BOOLEAN
               || var12 == IClass.BOOLEAN && this.getUnboxedType(var10) == IClass.BOOLEAN) {
               if (var1.operator != "==" && var1.operator != "!=") {
                  this.compileError("Operator \"" + var1.operator + "\" not allowed on boolean operands", var1.getLocation());
               }

               IClassLoader var7 = this.iClassLoader;
               if (var10 == var7.TYPE_java_lang_Boolean) {
                  this.unboxingConversion(var1, var7.TYPE_java_lang_Boolean, IClass.BOOLEAN);
               }

               this.compileGetValue(var1.rhs);
               if (var12 == var7.TYPE_java_lang_Boolean) {
                  this.unboxingConversion(var1, var7.TYPE_java_lang_Boolean, IClass.BOOLEAN);
               }

               this.if_icmpxx(var1, !var3 ? var8 ^ 1 : var8, var2);
               return;
            }

            if (!rawTypeOf(var10).isPrimitive() && !rawTypeOf(var12).isPrimitive()) {
               if (var1.operator != "==" && var1.operator != "!=") {
                  this.compileError("Operator \"" + var1.operator + "\" not allowed on reference operands", var1.getLocation());
               }

               if (!this.isCastReferenceConvertible(var10, var12) || !this.isCastReferenceConvertible(var12, var10)) {
                  this.compileError("Incomparable types \"" + var10 + "\" and \"" + var12 + "\"", var1.getLocation());
               }

               this.compileGetValue(var1.rhs);
               this.if_acmpxx(var1, !var3 ? var8 ^ 1 : var8, var2);
               return;
            }

            this.compileError("Cannot compare types \"" + var10 + "\" and \"" + var12 + "\"", var1.getLocation());
         }

         this.compileError("Boolean expression expected", var1.getLocation());
      } else {
         Object var4 = this.getConstantValue(var1.lhs);
         if (var4 instanceof Boolean) {
            if ((Boolean)var4 ^ var1.operator == "||") {
               this.compileBoolean(var1.rhs, var2, var3);
            } else {
               this.compileBoolean(var1.lhs, var2, var3);
               this.fakeCompile(var1.rhs);
            }
         } else {
            Object var5 = this.getConstantValue(var1.rhs);
            if (var5 instanceof Boolean) {
               if ((Boolean)var5 ^ var1.operator == "||") {
                  this.compileBoolean(var1.lhs, var2, var3);
               } else {
                  this.pop(var1.lhs, this.compileGetValue(var1.lhs));
                  this.compileBoolean(var1.rhs, var2, var3);
               }
            } else {
               if (var1.operator == "||" ^ !var3) {
                  this.compileBoolean(var1.lhs, var2, var3);
                  this.compileBoolean(var1.rhs, var2, var3);
               } else {
                  CodeContext.BasicBlock var6 = this.getCodeContext().new BasicBlock();
                  this.compileBoolean(var1.lhs, var6, !var3);
                  this.compileBoolean(var1.rhs, var2, var3);
                  var6.set();
               }
            }
         }
      }
   }

   private void compileBoolean2(Java.ParenthesizedExpression var1, CodeContext.Offset var2, boolean var3) throws CompileException {
      this.compileBoolean(var1.value, var2, var3);
   }

   private int compileContext(Java.Rvalue var1) throws CompileException {
      Integer var2 = var1.accept(new Visitor.RvalueVisitor<Integer, CompileException>() {
         @Nullable
         public Integer visitLvalue(Java.Lvalue var1) throws CompileException {
            return var1.accept(new Visitor.LvalueVisitor<Integer, CompileException>() {
               public Integer visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
                  return UnitCompiler.this.compileContext2(var1);
               }

               public Integer visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
                  return UnitCompiler.this.compileContext2(var1);
               }

               public Integer visitFieldAccess(Java.FieldAccess var1) throws CompileException {
                  return UnitCompiler.this.compileContext2(var1);
               }

               public Integer visitFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
                  return UnitCompiler.this.compileContext2(var1);
               }

               public Integer visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
                  return UnitCompiler.this.compileContext2(var1);
               }

               public Integer visitLocalVariableAccess(Java.LocalVariableAccess var1) {
                  return UnitCompiler.this.compileContext2(var1);
               }

               public Integer visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
                  return UnitCompiler.this.compileContext2(var1);
               }
            });
         }

         public Integer visitArrayLength(Java.ArrayLength var1) throws CompileException {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitAssignment(Java.Assignment var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitUnaryOperation(Java.UnaryOperation var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitBinaryOperation(Java.BinaryOperation var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitCast(Java.Cast var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitClassLiteral(Java.ClassLiteral var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitConditionalExpression(Java.ConditionalExpression var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitCrement(Java.Crement var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitInstanceof(Java.Instanceof var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitMethodInvocation(Java.MethodInvocation var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitIntegerLiteral(Java.IntegerLiteral var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitFloatingPointLiteral(Java.FloatingPointLiteral var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitBooleanLiteral(Java.BooleanLiteral var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitCharacterLiteral(Java.CharacterLiteral var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitStringLiteral(Java.StringLiteral var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitTextBlock(Java.TextBlock var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitNullLiteral(Java.NullLiteral var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitSimpleConstant(Java.SimpleConstant var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitNewArray(Java.NewArray var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitNewInitializedArray(Java.NewInitializedArray var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitNewClassInstance(Java.NewClassInstance var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitParameterAccess(Java.ParameterAccess var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitQualifiedThisReference(Java.QualifiedThisReference var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitThisReference(Java.ThisReference var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitLambdaExpression(Java.LambdaExpression var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitMethodReference(Java.MethodReference var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) {
            return UnitCompiler.this.compileContext2(var1);
         }

         public Integer visitArrayCreationReference(Java.ArrayCreationReference var1) {
            return UnitCompiler.this.compileContext2(var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   private int compileContext2(Java.Rvalue var1) {
      return 0;
   }

   private int compileContext2(Java.AmbiguousName var1) throws CompileException {
      return this.compileContext(this.toRvalueOrCompileException(this.reclassify(var1)));
   }

   private int compileContext2(Java.FieldAccess var1) throws CompileException {
      if (var1.field.isStatic()) {
         Java.Rvalue var2 = var1.lhs.toRvalue();
         if (var2 != null) {
            this.warning("CNSFA", "Left-hand side of static field access should be a type, not an rvalue", var1.lhs.getLocation());
            this.pop(var1.lhs, this.compileGetValue(var2));
         }

         return 0;
      } else {
         this.compileGetValue(this.toRvalueOrCompileException(var1.lhs));
         return 1;
      }
   }

   private int compileContext2(Java.ArrayLength var1) throws CompileException {
      if (!rawTypeOf(this.compileGetValue(var1.lhs)).isArray()) {
         this.compileError("Cannot determine length of non-array type", var1.getLocation());
      }

      return 1;
   }

   private int compileContext2(Java.ArrayAccessExpression var1) throws CompileException {
      IType var2 = this.compileGetValue(var1.lhs);
      if (!rawTypeOf(var2).isArray()) {
         this.compileError("Subscript not allowed on non-array type \"" + var2.toString() + "\"", var1.getLocation());
      }

      IType var3 = this.compileGetValue(var1.index);
      if (this.unaryNumericPromotion(var1.index, var3) != IClass.INT) {
         this.compileError("Index expression of type \"" + var3 + "\" cannot be promoted to \"int\"", var1.getLocation());
      }

      return 2;
   }

   private int compileContext2(Java.FieldAccessExpression var1) throws CompileException {
      return this.compileContext(this.determineValue(var1));
   }

   private int compileContext2(Java.SuperclassFieldAccessExpression var1) throws CompileException {
      return this.compileContext(this.determineValue(var1));
   }

   private int compileContext2(Java.ParenthesizedExpression var1) throws CompileException {
      return this.compileContext(var1.value);
   }

   private IType compileGet(Java.Rvalue var1) throws CompileException {
      IType var2 = var1.accept(new Visitor.RvalueVisitor<IType, CompileException>() {
         @Nullable
         public IType visitLvalue(Java.Lvalue var1) throws CompileException {
            return var1.accept(new Visitor.LvalueVisitor<IType, CompileException>() {
               public IType visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
                  return UnitCompiler.this.compileGet2(var1);
               }

               public IType visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
                  return UnitCompiler.this.compileGet2(var1);
               }

               public IType visitFieldAccess(Java.FieldAccess var1) throws CompileException {
                  return UnitCompiler.this.compileGet2(var1);
               }

               public IType visitFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
                  return UnitCompiler.this.compileGet2(var1);
               }

               public IType visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
                  return UnitCompiler.this.compileGet2(var1);
               }

               public IType visitLocalVariableAccess(Java.LocalVariableAccess var1) {
                  return UnitCompiler.this.compileGet2(var1);
               }

               public IType visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
                  return UnitCompiler.this.compileGet2(var1);
               }
            });
         }

         public IType visitArrayLength(Java.ArrayLength var1) {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitAssignment(Java.Assignment var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitUnaryOperation(Java.UnaryOperation var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitBinaryOperation(Java.BinaryOperation var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitCast(Java.Cast var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitClassLiteral(Java.ClassLiteral var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitConditionalExpression(Java.ConditionalExpression var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitCrement(Java.Crement var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitInstanceof(Java.Instanceof var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitMethodInvocation(Java.MethodInvocation var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitIntegerLiteral(Java.IntegerLiteral var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitFloatingPointLiteral(Java.FloatingPointLiteral var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitBooleanLiteral(Java.BooleanLiteral var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitCharacterLiteral(Java.CharacterLiteral var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitStringLiteral(Java.StringLiteral var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitTextBlock(Java.TextBlock var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitNullLiteral(Java.NullLiteral var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitSimpleConstant(Java.SimpleConstant var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitNewArray(Java.NewArray var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitNewInitializedArray(Java.NewInitializedArray var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitNewClassInstance(Java.NewClassInstance var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitParameterAccess(Java.ParameterAccess var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitQualifiedThisReference(Java.QualifiedThisReference var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitThisReference(Java.ThisReference var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitLambdaExpression(Java.LambdaExpression var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitMethodReference(Java.MethodReference var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }

         public IType visitArrayCreationReference(Java.ArrayCreationReference var1) throws CompileException {
            return UnitCompiler.this.compileGet2(var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   private IClass compileGet2(Java.BooleanRvalue var1) throws CompileException {
      CodeContext.BasicBlock var2 = this.getCodeContext().new BasicBlock();
      var2.setStackMap(this.getCodeContext().currentInserter().getStackMap());
      this.compileBoolean(var1, var2, true);
      this.consT(var1, 0);
      CodeContext.BasicBlock var3 = this.getCodeContext().new BasicBlock();
      this.gotO(var1, var3);
      var2.setBasicBlock();
      this.consT(var1, 1);
      var3.set();
      return IClass.BOOLEAN;
   }

   private IType compileGet2(Java.AmbiguousName var1) throws CompileException {
      return this.compileGet(this.toRvalueOrCompileException(this.reclassify(var1)));
   }

   private IType compileGet2(Java.LocalVariableAccess var1) {
      return this.load(var1, var1.localVariable);
   }

   private IType compileGet2(Java.FieldAccess var1) throws CompileException {
      this.checkAccessible(var1.field, var1.getEnclosingScope(), var1.getLocation());
      this.getfield(var1, var1.field);
      return var1.field.getType();
   }

   private IClass compileGet2(Java.ArrayLength var1) {
      this.arraylength(var1);
      return IClass.INT;
   }

   private IClass compileGet2(Java.ThisReference var1) throws CompileException {
      IClass var2 = this.getIClass(var1);
      this.referenceThis(var1, var2);
      return var2;
   }

   private IClass compileGet2(Java.LambdaExpression var1) throws CompileException {
      throw compileException(var1, "Compilation of lambda expression NYI");
   }

   private IClass compileGet2(Java.MethodReference var1) throws CompileException {
      throw compileException(var1, "Compilation of method reference NYI");
   }

   private IClass compileGet2(Java.ClassInstanceCreationReference var1) throws CompileException {
      throw compileException(var1, "Compilation of class instance creation reference NYI");
   }

   private IClass compileGet2(Java.ArrayCreationReference var1) throws CompileException {
      throw compileException(var1, "Compilation of array creation reference NYI");
   }

   private IType compileGet2(Java.QualifiedThisReference var1) throws CompileException {
      this.referenceThis(var1, this.getDeclaringClass(var1), this.getDeclaringTypeBodyDeclaration(var1), this.getTargetIType(var1));
      return this.getTargetIType(var1);
   }

   private IClass compileGet2(Java.ClassLiteral var1) throws CompileException {
      IType var2 = this.getType(var1.type);
      if (var2 instanceof IParameterizedType) {
         this.compileError("LHS of class literal must not be a parameterized type", var1.getLocation());
      }

      assert var2 instanceof IClass;
      IClass var3 = (IClass)var2;
      if (var3.isPrimitive()) {
         IClass var4 = var3 == IClass.VOID
            ? this.iClassLoader.TYPE_java_lang_Void
            : (
               var3 == IClass.BYTE
                  ? this.iClassLoader.TYPE_java_lang_Byte
                  : (
                     var3 == IClass.CHAR
                        ? this.iClassLoader.TYPE_java_lang_Character
                        : (
                           var3 == IClass.DOUBLE
                              ? this.iClassLoader.TYPE_java_lang_Double
                              : (
                                 var3 == IClass.FLOAT
                                    ? this.iClassLoader.TYPE_java_lang_Float
                                    : (
                                       var3 == IClass.INT
                                          ? this.iClassLoader.TYPE_java_lang_Integer
                                          : (
                                             var3 == IClass.LONG
                                                ? this.iClassLoader.TYPE_java_lang_Long
                                                : (
                                                   var3 == IClass.SHORT
                                                      ? this.iClassLoader.TYPE_java_lang_Short
                                                      : (var3 == IClass.BOOLEAN ? this.iClassLoader.TYPE_java_lang_Boolean : null)
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
         assert var4 != null;
         this.getfield(var1, var4, "TYPE", this.iClassLoader.TYPE_java_lang_Class, true);
      } else {
         this.consT(var1, var3);
      }

      return this.iClassLoader.TYPE_java_lang_Class;
   }

   private IType compileGet2(Java.Assignment var1) throws CompileException {
      if (var1.operator == "=") {
         int var5 = this.compileContext(var1.lhs);
         IType var6 = this.getType(var1.lhs);
         IType var7 = this.compileGetValue(var1.rhs);
         this.assignmentConversion(var1, var7, var6, this.getConstantValue(var1.rhs));
         this.dupxx(var1, var5);
         this.compileSet(var1.lhs);
         return var6;
      }

      int var2 = this.compileContext(var1.lhs);
      this.dupn(var1, var2);
      IType var3 = this.compileGet(var1.lhs);
      IType var4 = this.compileArithmeticBinaryOperation(var1, var3, var1.operator.substring(0, var1.operator.length() - 1).intern(), var1.rhs);
      if (!this.tryIdentityConversion(var4, var3) && !this.tryNarrowingPrimitiveConversion(var1, var4, var3)) {
         throw new InternalCompilerException(var1.getLocation(), "SNO: \"" + var1.operator + "\" reconversion failed");
      }

      this.dupx(var1);
      this.compileSet(var1.lhs);
      return var3;
   }

   private IType compileGet2(Java.ConditionalExpression var1) throws CompileException {
      IType var2 = this.getType2(var1);
      IType var3 = this.getType(var1.mhs);
      IType var4 = this.getType(var1.rhs);
      Object var5 = this.getConstantValue(var1.lhs);
      if (var5 instanceof Boolean) {
         if ((Boolean)var5) {
            this.compileGetValue(var1.mhs);
            this.castConversion(var1.mhs, var3, var2, NOT_CONSTANT);
         } else {
            this.compileGetValue(var1.rhs);
            this.castConversion(var1.rhs, var4, var2, NOT_CONSTANT);
         }

         return var2;
      } else {
         CodeContext.BasicBlock var8 = this.getCodeContext().new BasicBlock();
         CodeContext.BasicBlock var6 = this.getCodeContext().new BasicBlock();
         StackMap var7 = this.getCodeContext().currentInserter().getStackMap();
         this.compileBoolean(var1.lhs, var6, false);
         this.compileGetValue(var1.mhs);
         this.assignmentConversion(var1.mhs, var3, var2, NOT_CONSTANT);
         this.gotO(var1, var8);
         this.getCodeContext().currentInserter().setStackMap(var7);
         var6.setBasicBlock();
         this.compileGetValue(var1.rhs);
         this.assignmentConversion(var1.mhs, var4, var2, NOT_CONSTANT);
         var8.set();
         return var2;
      }
   }

   private IType commonSupertype(IType var1, IType var2) throws CompileException {
      return isAssignableFrom(var2, var1) ? var2 : this.commonSupertype2(var1, var2);
   }

   private IType commonSupertype2(IType var1, IType var2) throws CompileException {
      if (isAssignableFrom(var1, var2)) {
         return var1;
      }

      IClass var3 = rawTypeOf(var1).getSuperclass();
      if (var3 != null) {
         IType var4 = this.commonSupertype2(var3, var2);
         if (var4 != this.iClassLoader.TYPE_java_lang_Object) {
            return var4;
         }
      }

      for (IType var6 : getInterfaces(var1)) {
         IType var7 = this.commonSupertype2(var6, var2);
         if (var7 != this.iClassLoader.TYPE_java_lang_Object) {
            return var7;
         }
      }

      return this.iClassLoader.TYPE_java_lang_Object;
   }

   @Nullable
   private static Byte isByteConstant(@Nullable Object var0) {
      if (!(var0 instanceof Integer)) {
         return null;
      }

      int var1 = (Integer)var0;
      return var1 >= -128 && var1 <= 127 ? (byte)var1 : null;
   }

   private IType compileGet2(Java.Crement var1) throws CompileException {
      Java.LocalVariable var2 = this.isIntLv(var1);
      if (var2 != null) {
         if (!var1.pre) {
            this.load(var1, var2);
         }

         this.iinc(var1, var2, var1.operator);
         if (var1.pre) {
            this.load(var1, var2);
         }

         return IClass.INT;
      } else {
         int var3 = this.compileContext(var1.operand);
         this.dupn(var1, var3);
         IType var4 = this.compileGet(var1.operand);
         if (!var1.pre) {
            this.dupxx(var1, var3);
         }

         IClass var5 = this.unaryNumericPromotion(var1, var4);
         this.consT(var1, var5, 1);
         if (var1.operator == "++") {
            this.add(var1);
         } else if (var1.operator == "--") {
            this.sub(var1);
         } else {
            this.compileError("Unexpected operator \"" + var1.operator + "\"", var1.getLocation());
         }

         this.reverseUnaryNumericPromotion(var1, var5, var4);
         if (var1.pre) {
            this.dupxx(var1, var3);
         }

         this.compileSet(var1.operand);
         return var4;
      }
   }

   private IType compileGet2(Java.ArrayAccessExpression var1) throws CompileException {
      IType var2 = this.getType(var1);
      this.xaload(var1, var2);
      return var2;
   }

   private IType compileGet2(Java.FieldAccessExpression var1) throws CompileException {
      return this.compileGet(this.determineValue(var1));
   }

   private IType compileGet2(Java.SuperclassFieldAccessExpression var1) throws CompileException {
      return this.compileGet(this.determineValue(var1));
   }

   private IClass compileGet2(Java.UnaryOperation var1) throws CompileException {
      if (var1.operator == "!") {
         return this.compileGet2((Java.BooleanRvalue)var1);
      }

      if (var1.operator == "+") {
         return this.unaryNumericPromotion(var1, this.convertToPrimitiveNumericType(var1, this.compileGetValue(var1.operand)));
      }

      if (var1.operator == "-") {
         IClass var4 = (IClass)this.getConstantValue2(var1);
         if (var4 != NOT_CONSTANT) {
            return this.unaryNumericPromotion(var1, this.consT(var1, var4));
         }

         var4 = this.unaryNumericPromotion(var1, this.convertToPrimitiveNumericType(var1, this.compileGetValue(var1.operand)));
         this.neg(var1, var4);
         return var4;
      } else {
         if (var1.operator == "~") {
            IType var2 = this.compileGetValue(var1.operand);
            IClass var3 = this.unaryNumericPromotion(var1, var2);
            if (var3 == IClass.INT) {
               this.consT(var1, -1);
               this.xor(var1, 130);
               return IClass.INT;
            }

            if (var3 == IClass.LONG) {
               this.consT(var1, -1L);
               this.xor(var1, 131);
               return IClass.LONG;
            }

            this.compileError("Operator \"~\" not applicable to type \"" + var3 + "\"", var1.getLocation());
         }

         this.compileError("Unexpected operator \"" + var1.operator + "\"", var1.getLocation());
         return this.iClassLoader.TYPE_java_lang_Object;
      }
   }

   private IClass compileGet2(Java.Instanceof var1) throws CompileException {
      IType var2 = this.compileGetValue(var1.lhs);
      IType var3 = this.getType(var1.rhs);
      if (var3 instanceof IParameterizedType) {
         this.compileError("Cannot check against parameterized type", var1.getLocation());
         return IClass.BOOLEAN;
      }

      if (!isInterface(var2) && !isInterface(var3) && !isAssignableFrom(var2, var3) && !isAssignableFrom(var3, var2)) {
         this.compileError("\"" + var2 + "\" can never be an instance of \"" + var3 + "\"", var1.getLocation());
      } else {
         this.instanceoF(var1, var3);
      }

      return IClass.BOOLEAN;
   }

   @Nullable
   private static IType getComponentType(IType var0) {
      return rawTypeOf(var0).getComponentType();
   }

   private static boolean isPrimitive(IType var0) {
      return rawTypeOf(var0).isPrimitive();
   }

   @Nullable
   private static IType getSuperclass(IType var0) throws CompileException {
      return rawTypeOf(var0).getSuperclass();
   }

   private static boolean isInterface(IType var0) {
      return rawTypeOf(var0).isInterface();
   }

   private static IType[] getInterfaces(IType var0) throws CompileException {
      IClass[] var1 = rawTypeOf(var0).getInterfaces();
      IType[] var2 = new IType[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var1[var3];
      }

      return var2;
   }

   private static boolean isArray(IType var0) {
      return rawTypeOf(var0).isArray();
   }

   private static boolean isAssignableFrom(IType var0, IType var1) throws CompileException {
      return rawTypeOf(var0).isAssignableFrom(rawTypeOf(var1));
   }

   private IType compileGet2(Java.BinaryOperation var1) throws CompileException {
      return var1.operator != "||"
            && var1.operator != "&&"
            && var1.operator != "=="
            && var1.operator != "!="
            && var1.operator != "<"
            && var1.operator != ">"
            && var1.operator != "<="
            && var1.operator != ">="
         ? this.compileArithmeticOperation(var1, null, var1.unrollLeftAssociation(), var1.operator)
         : this.compileGet2((Java.BooleanRvalue)var1);
   }

   private IType compileGet2(Java.Cast var1) throws CompileException {
      IType var2 = this.getType(var1.targetType);
      IType var3 = this.compileGetValue(var1.value);
      if (this.tryCastConversion(var1, var3, var2, this.getConstantValue2(var1.value))) {
         return var2;
      } else {
         IClass var4 = this.isBoxingConvertible(var3);
         if (var4 != null && this.isWideningReferenceConvertible(var4, var2)) {
            this.boxingConversion(var1, var3, var4);
            return var2;
         } else {
            IClass var5 = this.isUnboxingConvertible(var3);
            if (var5 != null && this.isWideningPrimitiveConvertible(var5, var2)) {
               this.unboxingConversion(var1, var3, var5);
               this.tryWideningPrimitiveConversion(var1, var5, var2);
               return var2;
            } else {
               this.compileError("Cannot cast \"" + var3 + "\" to \"" + var2 + "\"", var1.getLocation());
               return var2;
            }
         }
      }
   }

   private IType compileGet2(Java.ParenthesizedExpression var1) throws CompileException {
      return this.compileGet(var1.value);
   }

   private IClass compileGet2(Java.MethodInvocation var1) throws CompileException {
      IClass.IMethod var2 = this.findIMethod(var1);
      Java.Atom var3 = var1.target;
      if (var3 == null) {
         Java.Scope var6 = var1.getEnclosingScope();

         while (!(var6 instanceof Java.TypeBodyDeclaration)) {
            var6 = var6.getEnclosingScope();
         }

         Java.TypeBodyDeclaration var4 = (Java.TypeBodyDeclaration)var6;
         if (!(var6 instanceof Java.AbstractTypeDeclaration)) {
            var6 = var6.getEnclosingScope();
         }

         Java.AbstractTypeDeclaration var5 = (Java.AbstractTypeDeclaration)var6;
         if (var2.isStatic()) {
            this.warning("IASM", "Implicit access to static method \"" + var2.toString() + "\"", var1.getLocation());
         } else {
            this.warning("IANSM", "Implicit access to non-static method \"" + var2.toString() + "\"", var1.getLocation());
            if (isStaticContext(var4)) {
               this.compileError("Instance method \"" + var2.toString() + "\" cannot be invoked in static context", var1.getLocation());
            }

            this.referenceThis(var1, var5, var4, var2.getDeclaringIClass());
         }
      } else if (this.isType(var3)) {
         this.getType(this.toTypeOrCompileException(var3));
         if (!var2.isStatic()) {
            this.compileError("Instance method \"" + var1.methodName + "\" cannot be invoked in static context", var1.getLocation());
         }
      } else {
         Java.Rvalue var11 = this.toRvalueOrCompileException(var3);
         if (var2.isStatic()) {
            if (mayHaveSideEffects(var11)) {
               this.pop(var3, this.compileGetValue(var11));
            }
         } else {
            this.compileGetValue(var11);
            if (this.getCodeContext().peekNullOperand()) {
               this.compileError("Method invocation target is always null");
               this.getCodeContext().popOperand();
               this.getCodeContext().pushObjectOperand(var2.getDeclaringIClass().getDescriptor());
            }
         }
      }

      IClass[] var12 = var2.getParameterTypes();
      Object var13 = null;
      int var15 = var1.arguments.length;
      if (var2.isVarargs() && var2.argsNeedAdjust()) {
         var13 = new Java.Rvalue[var12.length];
         Java.Rvalue[] var7 = new Java.Rvalue[var15 - var12.length + 1];
         Location var8 = var1.getLocation();
         if (var7.length > 0) {
            int var9 = 0;

            for (int var10 = var12.length - 1; var9 < var7.length; var10++) {
               var7[var9] = var1.arguments[var10];
               var9++;
            }
         }

         for (int var17 = var12.length - 2; var17 >= 0; var17--) {
            ((Object[])var13)[var17] = var1.arguments[var17];
         }

         ((Object[])var13)[((Object[])var13).length - 1] = new Java.NewInitializedArray(var8, var12[var12.length - 1], new Java.ArrayInitializer(var8, var7));
      } else {
         var13 = var1.arguments;
      }

      for (int var16 = 0; var16 < ((Object[])var13).length; var16++) {
         this.assignmentConversion(
            var1, this.compileGetValue((Java.Rvalue)((Object[])var13)[var16]), var12[var16], this.getConstantValue((Java.Rvalue)((Object[])var13)[var16])
         );
      }

      this.checkAccessible(var2, var1.getEnclosingScope(), var1.getLocation());
      if (!var2.getDeclaringIClass().isInterface() && !var2.isStatic() && var2.getAccess() == Access.PRIVATE) {
         this.invoke(
            var1, 184, var2.getDeclaringIClass(), var2.getName() + '$', var2.getDescriptor().prependParameter(var2.getDeclaringIClass().getDescriptor()), false
         );
      } else {
         this.invokeMethod(var1, var2);
      }

      return var2.getReturnType();
   }

   private static boolean isStaticContext(Java.TypeBodyDeclaration var0) {
      if (!(var0 instanceof Java.FieldDeclaration)) {
         if (var0 instanceof Java.MethodDeclarator) {
            return ((Java.MethodDeclarator)var0).isStatic();
         } else if (var0 instanceof Java.Initializer) {
            return ((Java.Initializer)var0).isStatic();
         } else {
            return var0 instanceof Java.MemberClassDeclaration ? ((Java.MemberClassDeclaration)var0).isStatic() : false;
         }
      } else {
         return ((Java.FieldDeclaration)var0).isStatic() || ((Java.FieldDeclaration)var0).getDeclaringType() instanceof Java.InterfaceDeclaration;
      }
   }

   private static boolean mayHaveSideEffects(Java.ArrayInitializerOrRvalue... var0) {
      for (Java.ArrayInitializerOrRvalue var4 : var0) {
         if (mayHaveSideEffects(var4)) {
            return true;
         }
      }

      return false;
   }

   private static boolean mayHaveSideEffects(Java.ArrayInitializerOrRvalue var0) {
      Boolean var1 = var0.accept(MAY_HAVE_SIDE_EFFECTS_VISITOR);
      assert var1 != null;
      return var1;
   }

   private IClass compileGet2(Java.SuperclassMethodInvocation var1) throws CompileException {
      IClass.IMethod var2 = this.findIMethod(var1);
      Java.Scope var3 = var1.getEnclosingScope();

      while (var3 instanceof Java.Statement || var3 instanceof Java.CatchClause) {
         var3 = var3.getEnclosingScope();
      }

      Java.FunctionDeclarator var4 = var3 instanceof Java.FunctionDeclarator ? (Java.FunctionDeclarator)var3 : null;
      if (var4 == null) {
         this.compileError("Cannot invoke superclass method in non-method scope", var1.getLocation());
         return IClass.INT;
      }

      if (var4 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var4).isStatic()) {
         this.compileError("Cannot invoke superclass method in static context", var1.getLocation());
      }

      this.load(var1, this.resolve(var4.getDeclaringType()), 0);
      IClass[] var5 = var2.getParameterTypes();

      for (int var6 = 0; var6 < var1.arguments.length; var6++) {
         this.assignmentConversion(var1, this.compileGetValue(var1.arguments[var6]), var5[var6], this.getConstantValue(var1.arguments[var6]));
      }

      this.invoke(var1, 183, var2.getDeclaringIClass(), var2.getName(), var2.getDescriptor(), false);
      return var2.getReturnType();
   }

   private IType compileGet2(Java.NewClassInstance var1) throws CompileException {
      IType var2;
      if (var1.iType != null) {
         var2 = var1.iType;
      } else {
         assert var1.type != null;
         var2 = var1.iType = this.getType(var1.type);
      }

      IClass var3 = rawTypeOf(var2);
      if (var3.isInterface()) {
         this.compileError("Cannot instantiate \"" + var2 + "\"", var1.getLocation());
      }

      this.checkAccessible(var3, var1.getEnclosingScope(), var1.getLocation());
      if (var3.isAbstract()) {
         this.compileError("Cannot instantiate abstract \"" + var2 + "\"", var1.getLocation());
      }

      Java.Rvalue var4;
      if (var1.qualification != null) {
         if (var3.getOuterIClass() == null) {
            this.compileError("Static member class cannot be instantiated with qualified NEW");
         }

         var4 = var1.qualification;
      } else {
         Java.Scope var5 = var1.getEnclosingScope();

         while (!(var5 instanceof Java.TypeBodyDeclaration)) {
            var5 = var5.getEnclosingScope();
         }

         Java.TypeBodyDeclaration var6 = (Java.TypeBodyDeclaration)var5;
         Java.TypeDeclaration var7 = (Java.TypeDeclaration)var5.getEnclosingScope();
         if (!(var7 instanceof Java.AbstractClassDeclaration)
            || var6 instanceof Java.MemberClassDeclaration && ((Java.MemberClassDeclaration)var6).isStatic()
            || var6 instanceof Java.PackageMemberClassDeclaration && ((Java.PackageMemberClassDeclaration)var6).isStatic()) {
            if (var3.getOuterIClass() != null) {
               this.compileError(
                  "Instantiation of \"" + (var1.type != null ? var1.type.toString() : String.valueOf(var1.iType)) + "\" requires an enclosing instance",
                  var1.getLocation()
               );
            }

            var4 = null;
         } else {
            IClass var8 = var3.getDeclaringIClass();
            if (var8 == null) {
               var4 = null;
            } else {
               var4 = new Java.QualifiedThisReference(var1.getLocation(), new Java.SimpleType(var1.getLocation(), var8));
               var4.setEnclosingScope(var1.getEnclosingScope());
            }
         }
      }

      this.neW(var1, var2);
      this.dup(var1);
      this.invokeConstructor(var1, var1.getEnclosingScope(), var4, var2, var1.arguments);
      this.getCodeContext().popUninitializedVariableOperand();
      this.getCodeContext().pushObjectOperand(var3.getDescriptor());
      return var2;
   }

   private IClass compileGet2(Java.NewAnonymousClassInstance var1) throws CompileException {
      Java.AnonymousClassDeclaration var2 = var1.anonymousClassDeclaration;
      IClass var3 = this.resolve(var2).getSuperclass();
      assert var3 != null;
      IClass.IConstructor[] var4 = var3.getDeclaredIConstructors();
      if (var4.length == 0) {
         throw new InternalCompilerException(var1.getLocation(), "SNO: Superclass has no constructors");
      }

      IClass.IConstructor var5 = (IClass.IConstructor)this.findMostSpecificIInvocable(var1, var4, var1.arguments, var2);
      Location var6 = var1.getLocation();
      Java.Rvalue var7 = var1.qualification;
      IClass[] var8 = var5.getParameterTypes();
      ArrayList var10 = new ArrayList();
      if (var7 != null) {
         var10.add(
            new Java.FunctionDeclarator.FormalParameter(var6, accessModifiers(var6, "final"), new Java.SimpleType(var6, this.getType(var7)), "this$base")
         );
      }

      for (int var11 = 0; var11 < var8.length; var11++) {
         var10.add(new Java.FunctionDeclarator.FormalParameter(var6, accessModifiers(var6, "final"), new Java.SimpleType(var6, var8[var11]), "p" + var11));
      }

      Java.FunctionDeclarator.FormalParameters var9 = new Java.FunctionDeclarator.FormalParameters(
         var6, var10.toArray(new Java.FunctionDeclarator.FormalParameter[var10.size()]), false
      );
      IClass[] var23 = var5.getThrownExceptions();
      Java.Type[] var22 = new Java.Type[var23.length];

      for (int var12 = 0; var12 < var23.length; var12++) {
         var22[var12] = new Java.SimpleType(var6, var23[var12]);
      }

      int var24 = 0;
      Java.ParameterAccess var25;
      if (var7 == null) {
         var25 = null;
      } else {
         var25 = new Java.ParameterAccess(var6, var9.parameters[var24++]);
      }

      Java.Rvalue[] var13 = new Java.Rvalue[var8.length];

      for (int var14 = 0; var14 < var8.length; var14++) {
         var13[var14] = new Java.ParameterAccess(var6, var9.parameters[var24++]);
      }

      var2.addConstructor(
         new Java.ConstructorDeclarator(
            var6, null, new Java.Modifier[0], var9, var22, new Java.SuperConstructorInvocation(var6, var25, var13), Collections.emptyList()
         )
      );
      IClass var26 = this.resolve(var1.anonymousClassDeclaration);

      try {
         this.compile(var2);
         IClass var15 = this.resolve(var2);
         this.neW(var1, var15);
         this.dup(var1);
         Java.Rvalue[] var16;
         if (var7 == null) {
            var16 = var1.arguments;
         } else {
            var16 = new Java.Rvalue[var1.arguments.length + 1];
            var16[0] = var7;
            System.arraycopy(var1.arguments, 0, var16, 1, var1.arguments.length);
         }

         Java.Scope var17 = var1.getEnclosingScope();

         while (!(var17 instanceof Java.TypeBodyDeclaration)) {
            var17 = var17.getEnclosingScope();
         }

         Java.ThisReference var18;
         if (isStaticContext((Java.TypeBodyDeclaration)var17)) {
            var18 = null;
         } else {
            var18 = new Java.ThisReference(var6);
            var18.setEnclosingScope(var1.getEnclosingScope());
         }

         this.invokeConstructor(var1, var1.getEnclosingScope(), var18, var26, var16);
         this.getCodeContext().popUninitializedVariableOperand();
         this.getCodeContext().pushObjectOperand(var26.getDescriptor());
      } finally {
         var2.constructors.remove(var2.constructors.size() - 1);
      }

      return var26;
   }

   private IType compileGet2(Java.ParameterAccess var1) throws CompileException {
      Java.LocalVariable var2 = this.getLocalVariable(var1.formalParameter);
      this.load(var1, var2);
      return var2.type;
   }

   private IClass compileGet2(Java.NewArray var1) throws CompileException {
      for (Java.Rvalue var5 : var1.dimExprs) {
         IType var6 = this.compileGetValue(var5);
         if (var6 != IClass.INT && this.unaryNumericPromotion(var1, var6) != IClass.INT) {
            this.compileError("Invalid array size expression type", var1.getLocation());
         }
      }

      return this.newArray(var1, var1.dimExprs.length, var1.dims, this.getType(var1.type));
   }

   private IType compileGet2(Java.NewInitializedArray var1) throws CompileException {
      IType var2 = this.getType2(var1);
      this.compileGetValue(var1.arrayInitializer, var2);
      return var2;
   }

   private void compileGetValue(Java.ArrayInitializer var1, IType var2) throws CompileException {
      if (!(var2 instanceof IClass) || !((IClass)var2).isArray()) {
         this.compileError("Array initializer not allowed for non-array type \"" + var2.toString() + "\"");
      }

      IClass var3 = ((IClass)var2).getComponentType();
      assert var3 != null;
      this.consT(var1, Integer.valueOf(var1.values.length));
      this.newArray(var1, 1, 0, var3);

      for (int var4 = 0; var4 < var1.values.length; var4++) {
         Java.ArrayInitializerOrRvalue var5 = var1.values[var4];
         this.dup(var5);
         this.consT(var1, var4);
         this.compile(var5, var3);
         this.arraystore(var5, var3);
      }
   }

   private IClass compileGet2(Java.Literal var1) throws CompileException {
      return this.consT(var1, this.getConstantValue(var1));
   }

   private IClass compileGet2(Java.SimpleConstant var1) throws CompileException {
      return this.consT(var1, var1.value);
   }

   private IType compileGetValue(Java.Rvalue var1) throws CompileException {
      Object var2 = this.getConstantValue(var1);
      if (var2 != NOT_CONSTANT) {
         this.fakeCompile(var1);
         this.consT(var1, var2);
         return this.getType(var1);
      }

      try {
         this.compileContext(var1);
         return this.compileGet(var1);
      } catch (RuntimeException var4) {
         throw new InternalCompilerException(var1.getLocation(), "Compiling \"" + var1 + "\"", var4);
      }
   }

   @Nullable
   public final Object getConstantValue(Java.ArrayInitializerOrRvalue var1) throws CompileException {
      return var1.accept(new Visitor.ArrayInitializerOrRvalueVisitor<Object, CompileException>() {
         @Nullable
         @Override
         public Object visitArrayInitializer(Java.ArrayInitializer var1) {
            return UnitCompiler.NOT_CONSTANT;
         }

         @Nullable
         @Override
         public Object visitRvalue(Java.Rvalue var1) throws CompileException {
            return UnitCompiler.this.getConstantValue(var1);
         }
      });
   }

   @Nullable
   public final Object getConstantValue(Java.Rvalue var1) throws CompileException {
      return var1.constantValue != Java.Rvalue.CONSTANT_VALUE_UNKNOWN
         ? var1.constantValue
         : (var1.constantValue = var1.accept(new Visitor.RvalueVisitor<Object, CompileException>() {
            @Nullable
            @Override
            public Object visitLvalue(Java.Lvalue var1) throws CompileException {
               return var1.accept(new Visitor.LvalueVisitor<Object, CompileException>() {
                  @Nullable
                  @Override
                  public Object visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
                     return UnitCompiler.this.getConstantValue2(var1);
                  }

                  @Nullable
                  @Override
                  public Object visitArrayAccessExpression(Java.ArrayAccessExpression var1) {
                     return UnitCompiler.this.getConstantValue2(var1);
                  }

                  @Nullable
                  @Override
                  public Object visitFieldAccess(Java.FieldAccess var1) throws CompileException {
                     return UnitCompiler.this.getConstantValue2(var1);
                  }

                  @Nullable
                  @Override
                  public Object visitFieldAccessExpression(Java.FieldAccessExpression var1) {
                     return UnitCompiler.this.getConstantValue2(var1);
                  }

                  @Nullable
                  @Override
                  public Object visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) {
                     return UnitCompiler.this.getConstantValue2(var1);
                  }

                  @Nullable
                  @Override
                  public Object visitLocalVariableAccess(Java.LocalVariableAccess var1) throws CompileException {
                     return UnitCompiler.this.getConstantValue2(var1);
                  }

                  @Nullable
                  @Override
                  public Object visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
                     return UnitCompiler.this.getConstantValue2(var1);
                  }
               });
            }

            @Nullable
            @Override
            public Object visitArrayLength(Java.ArrayLength var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitAssignment(Java.Assignment var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitUnaryOperation(Java.UnaryOperation var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitBinaryOperation(Java.BinaryOperation var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitCast(Java.Cast var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitClassLiteral(Java.ClassLiteral var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitConditionalExpression(Java.ConditionalExpression var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitCrement(Java.Crement var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitInstanceof(Java.Instanceof var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitMethodInvocation(Java.MethodInvocation var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitIntegerLiteral(Java.IntegerLiteral var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitFloatingPointLiteral(Java.FloatingPointLiteral var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitBooleanLiteral(Java.BooleanLiteral var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitCharacterLiteral(Java.CharacterLiteral var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitStringLiteral(Java.StringLiteral var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitTextBlock(Java.TextBlock var1) throws CompileException {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitNullLiteral(Java.NullLiteral var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitSimpleConstant(Java.SimpleConstant var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitNewArray(Java.NewArray var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitNewInitializedArray(Java.NewInitializedArray var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitNewClassInstance(Java.NewClassInstance var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitParameterAccess(Java.ParameterAccess var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitQualifiedThisReference(Java.QualifiedThisReference var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitThisReference(Java.ThisReference var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitLambdaExpression(Java.LambdaExpression var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitMethodReference(Java.MethodReference var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }

            @Nullable
            @Override
            public Object visitArrayCreationReference(Java.ArrayCreationReference var1) {
               return UnitCompiler.this.getConstantValue2(var1);
            }
         }));
   }

   @Nullable
   private Object getConstantValue2(Java.Rvalue var1) {
      return NOT_CONSTANT;
   }

   @Nullable
   private Object getConstantValue2(Java.AmbiguousName var1) throws CompileException {
      return this.getConstantValue(this.toRvalueOrCompileException(this.reclassify(var1)));
   }

   @Nullable
   private Object getConstantValue2(Java.FieldAccess var1) throws CompileException {
      return var1.field.getConstantValue();
   }

   @Nullable
   private Object getConstantValue2(Java.UnaryOperation var1) throws CompileException {
      if (var1.operator == "+") {
         return this.getConstantValue(var1.operand);
      }

      if (var1.operator == "-") {
         if (var1.operand instanceof Java.IntegerLiteral) {
            String var3 = ((Java.Literal)var1.operand).value;
            if (TWO_E_31_INTEGER.matcher(var3).matches()) {
               return Integer.MIN_VALUE;
            }

            if (TWO_E_63_LONG.matcher(var3).matches()) {
               return Long.MIN_VALUE;
            }
         }

         Object var4 = this.getConstantValue(var1.operand);
         if (var4 == NOT_CONSTANT) {
            return NOT_CONSTANT;
         } else if (var4 instanceof Byte) {
            return (byte)(-(Byte)var4);
         } else if (var4 instanceof Short) {
            return (short)(-(Short)var4);
         } else if (var4 instanceof Integer) {
            return -(Integer)var4;
         } else if (var4 instanceof Long) {
            return -(Long)var4;
         } else if (var4 instanceof Float) {
            return -(Float)var4;
         } else {
            return var4 instanceof Double ? -(Double)var4 : NOT_CONSTANT;
         }
      } else if (var1.operator == "!") {
         Object var2 = this.getConstantValue(var1.operand);
         return var2 == Boolean.TRUE ? Boolean.FALSE : (var2 == Boolean.FALSE ? Boolean.TRUE : NOT_CONSTANT);
      } else {
         return NOT_CONSTANT;
      }
   }

   @Nullable
   private Object getConstantValue2(Java.ConditionalExpression var1) throws CompileException {
      Object var2 = this.getConstantValue(var1.lhs);
      if (!(var2 instanceof Boolean)) {
         return NOT_CONSTANT;
      } else {
         IType var3 = this.getType2(var1);
         if (!isPrimitive(var3) && var3 != this.iClassLoader.TYPE_java_lang_String) {
            return NOT_CONSTANT;
         } else if ((Boolean)var2) {
            this.fakeCompile(var1.rhs);
            return this.getConstantValue(var1.mhs);
         } else {
            this.fakeCompile(var1.mhs);
            return this.getConstantValue(var1.rhs);
         }
      }
   }

   @Nullable
   private Object getConstantValue2(Java.BinaryOperation var1) throws CompileException {
      if (var1.operator != "|"
         && var1.operator != "^"
         && var1.operator != "&"
         && var1.operator != "*"
         && var1.operator != "/"
         && var1.operator != "%"
         && var1.operator != "+"
         && var1.operator != "-"
         && var1.operator != "=="
         && var1.operator != "!=") {
         if (var1.operator == "&&" || var1.operator == "||") {
            Object var11 = this.getConstantValue(var1.lhs);
            if (var11 instanceof Boolean) {
               boolean var13 = (Boolean)var11;
               return var1.operator == "&&"
                  ? (var13 ? this.getConstantValue(var1.rhs) : Boolean.FALSE)
                  : (var13 ? Boolean.TRUE : this.getConstantValue(var1.rhs));
            }
         }

         return NOT_CONSTANT;
      } else {
         ArrayList var2 = new ArrayList();
         Iterator var3 = var1.unrollLeftAssociation();

         while (var3.hasNext()) {
            Object var4 = this.getConstantValue((Java.Rvalue)var3.next());
            if (var4 == NOT_CONSTANT) {
               return NOT_CONSTANT;
            }

            var2.add(var4);
         }

         var3 = var2.iterator();
         Object var14 = var3.next();

         while (var3.hasNext()) {
            if (var14 == NOT_CONSTANT) {
               return NOT_CONSTANT;
            }

            Object var5 = var3.next();
            if (var1.operator == "+" && (var14 instanceof String || var5 instanceof String)) {
               StringBuilder var19 = new StringBuilder(var14.toString()).append(var5);

               while (var3.hasNext()) {
                  var19.append(var3.next().toString());
               }

               return var19.toString();
            }

            if (var14 instanceof Number && var5 instanceof Number) {
               try {
                  if (var14 instanceof Double || var5 instanceof Double) {
                     double var18 = ((Number)var14).doubleValue();
                     double var22 = ((Number)var5).doubleValue();
                     var14 = var1.operator == "*"
                        ? var18 * var22
                        : (
                           var1.operator == "/"
                              ? var18 / var22
                              : (
                                 var1.operator == "%"
                                    ? var18 % var22
                                    : (
                                       var1.operator == "+"
                                          ? var18 + var22
                                          : (
                                             var1.operator == "-"
                                                ? var18 - var22
                                                : (var1.operator == "==" ? var18 == var22 : (var1.operator == "!=" ? var18 != var22 : NOT_CONSTANT))
                                          )
                                    )
                              )
                        );
                     continue;
                  }

                  if (var14 instanceof Float || var5 instanceof Float) {
                     float var17 = ((Number)var14).floatValue();
                     float var21 = ((Number)var5).floatValue();
                     var14 = var1.operator == "*"
                        ? var17 * var21
                        : (
                           var1.operator == "/"
                              ? var17 / var21
                              : (
                                 var1.operator == "%"
                                    ? var17 % var21
                                    : (
                                       var1.operator == "+"
                                          ? var17 + var21
                                          : (
                                             var1.operator == "-"
                                                ? var17 - var21
                                                : (var1.operator == "==" ? var17 == var21 : (var1.operator == "!=" ? var17 != var21 : NOT_CONSTANT))
                                          )
                                    )
                              )
                        );
                     continue;
                  }

                  if (var14 instanceof Long || var5 instanceof Long) {
                     long var16 = ((Number)var14).longValue();
                     long var8 = ((Number)var5).longValue();
                     var14 = var1.operator == "|"
                        ? var16 | var8
                        : (
                           var1.operator == "^"
                              ? var16 ^ var8
                              : (
                                 var1.operator == "&"
                                    ? var16 & var8
                                    : (
                                       var1.operator == "*"
                                          ? var16 * var8
                                          : (
                                             var1.operator == "/"
                                                ? var16 / var8
                                                : (
                                                   var1.operator == "%"
                                                      ? var16 % var8
                                                      : (
                                                         var1.operator == "+"
                                                            ? var16 + var8
                                                            : (
                                                               var1.operator == "-"
                                                                  ? var16 - var8
                                                                  : (
                                                                     var1.operator == "=="
                                                                        ? var16 == var8
                                                                        : (var1.operator == "!=" ? var16 != var8 : NOT_CONSTANT)
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        );
                     continue;
                  }

                  if (var14 instanceof Integer
                     || var14 instanceof Byte
                     || var14 instanceof Short
                     || var5 instanceof Integer
                     || var14 instanceof Byte
                     || var14 instanceof Short) {
                     int var15 = ((Number)var14).intValue();
                     int var20 = ((Number)var5).intValue();
                     var14 = var1.operator == "|"
                        ? var15 | var20
                        : (
                           var1.operator == "^"
                              ? var15 ^ var20
                              : (
                                 var1.operator == "&"
                                    ? var15 & var20
                                    : (
                                       var1.operator == "*"
                                          ? var15 * var20
                                          : (
                                             var1.operator == "/"
                                                ? var15 / var20
                                                : (
                                                   var1.operator == "%"
                                                      ? var15 % var20
                                                      : (
                                                         var1.operator == "+"
                                                            ? var15 + var20
                                                            : (
                                                               var1.operator == "-"
                                                                  ? var15 - var20
                                                                  : (
                                                                     var1.operator == "=="
                                                                        ? var15 == var20
                                                                        : (var1.operator == "!=" ? var15 != var20 : NOT_CONSTANT)
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        );
                     continue;
                  }
               } catch (ArithmeticException var10) {
                  return NOT_CONSTANT;
               }

               throw new IllegalStateException();
            } else if (var14 instanceof Character && var5 instanceof Character) {
               char var6 = (Character)var14;
               char var7 = (Character)var5;
               var14 = var1.operator == "==" ? var6 == var7 : (var1.operator == "!=" ? var6 != var7 : NOT_CONSTANT);
            } else {
               if (var14 != null && var5 != null) {
                  return NOT_CONSTANT;
               }

               var14 = var1.operator == "==" ? var14 == var5 : (var1.operator == "!=" ? var14 != var5 : NOT_CONSTANT);
            }
         }

         return var14;
      }
   }

   private Object getConstantValue2(Java.Cast var1) throws CompileException {
      Object var2 = this.getConstantValue(var1.value);
      if (var2 == NOT_CONSTANT) {
         return NOT_CONSTANT;
      }

      if (var2 instanceof Number) {
         IType var3 = this.getType(var1.targetType);
         if (var3 == IClass.BYTE) {
            return ((Number)var2).byteValue();
         }

         if (var3 == IClass.SHORT) {
            return ((Number)var2).shortValue();
         }

         if (var3 == IClass.INT) {
            return ((Number)var2).intValue();
         }

         if (var3 == IClass.LONG) {
            return ((Number)var2).longValue();
         }

         if (var3 == IClass.FLOAT) {
            return ((Number)var2).floatValue();
         }

         if (var3 == IClass.DOUBLE) {
            return ((Number)var2).doubleValue();
         }
      }

      return NOT_CONSTANT;
   }

   @Nullable
   private Object getConstantValue2(Java.ParenthesizedExpression var1) throws CompileException {
      return this.getConstantValue(var1.value);
   }

   @Nullable
   private Object getConstantValue2(Java.LocalVariableAccess var1) throws CompileException {
      if (var1.getEnclosingScope() instanceof Java.IfStatement) {
         Java.IfStatement var2 = (Java.IfStatement)var1.getEnclosingScope();
         if (var2.condition instanceof Java.AmbiguousName) {
            Java.Atom var3 = ((Java.AmbiguousName)var2.condition).reclassified;
            if (var3 instanceof Java.LocalVariableAccess) {
               Java.LocalVariable var4 = ((Java.LocalVariableAccess)var3).localVariable;
               List var5 = var2.getEnclosingScope() instanceof Java.FunctionDeclarator
                  ? ((Java.FunctionDeclarator)var2.getEnclosingScope()).statements
                  : (var2.getEnclosingScope() instanceof Java.Block ? ((Java.Block)var2.getEnclosingScope()).statements : null);
               if (var5 != null) {
                  int var6 = var5.indexOf(var2);
                  boolean var7 = false;

                  for (int var8 = var6 - 1; var8 >= 0; var8--) {
                     Java.BlockStatement var9 = (Java.BlockStatement)var5.get(var8);
                     if (!(var9 instanceof Java.LocalVariableDeclarationStatement)) {
                        break;
                     }

                     Java.LocalVariableDeclarationStatement var10 = (Java.LocalVariableDeclarationStatement)var9;

                     for (int var11 = var10.variableDeclarators.length - 1; var11 >= 0; var11--) {
                        Java.VariableDeclarator var12 = var10.variableDeclarators[var11];
                        Java.ArrayInitializerOrRvalue var13 = var12.initializer;
                        if (var12.localVariable == var4) {
                           if (!var10.isFinal() && var7) {
                              return NOT_CONSTANT;
                           }

                           return this.getConstantValue(var13);
                        }

                        if (var13 != null) {
                           var7 |= mayHaveSideEffects(var13);
                        }
                     }
                  }
               }
            }
         }
      }

      return NOT_CONSTANT;
   }

   private Object getConstantValue2(Java.IntegerLiteral var1) throws CompileException {
      String var2 = var1.value.toLowerCase();

      while (true) {
         int var3 = var2.indexOf(95);
         if (var3 == -1) {
            boolean var4;
            byte var8;
            if (var2.startsWith("0x")) {
               var8 = 16;
               var4 = false;
               var2 = var2.substring(2);
            } else if (var2.startsWith("0b")) {
               var8 = 2;
               var4 = false;
               var2 = var2.substring(2);
            } else if (var2.startsWith("0") && !"0".equals(var2) && !"0l".equals(var2)) {
               var8 = 8;
               var4 = false;
               var2 = var2.substring(1);
            } else {
               var8 = 10;
               var4 = true;
            }

            try {
               if (var2.endsWith("l")) {
                  var2 = var2.substring(0, var2.length() - 1);
                  return var4 ? Long.parseLong(var2, var8) : Numbers.parseUnsignedLong(var2, var8);
               } else {
                  return var4 ? Integer.parseInt(var2, var8) : Numbers.parseUnsignedInt(var2, var8);
               }
            } catch (NumberFormatException var6) {
               throw compileException(var1, "Invalid integer literal \"" + var1.value + "\"");
            }
         }

         var2 = var2.substring(0, var3) + var2.substring(var3 + 1);
      }
   }

   private Object getConstantValue2(Java.FloatingPointLiteral var1) throws CompileException {
      String var2 = var1.value;

      while (true) {
         int var3 = var2.indexOf(95);
         if (var3 == -1) {
            char var11 = var2.charAt(var2.length() - 1);
            if (var11 != 'f' && var11 != 'F') {
               if (var11 == 'd' || var11 == 'D') {
                  var2 = var2.substring(0, var2.length() - 1);
               }

               double var12;
               try {
                  var12 = Double.parseDouble(var2);
               } catch (NumberFormatException var8) {
                  throw new InternalCompilerException(var1.getLocation(), "SNO: parsing double literal \"" + var2 + "\": " + var8.getMessage(), var8);
               }

               if (Double.isInfinite(var12)) {
                  throw compileException(var1, "Value of double literal \"" + var2 + "\" is out of range");
               }

               if (Double.isNaN(var12)) {
                  throw new InternalCompilerException(var1.getLocation(), "SNO: parsing double literal \"" + var2 + "\" results is NaN");
               }

               if (var12 == 0.0) {
                  for (int var13 = 0; var13 < var2.length(); var13++) {
                     char var7 = var2.charAt(var13);
                     if ("123456789".indexOf(var7) != -1) {
                        throw compileException(var1, "Literal \"" + var2 + "\" is too small to be represented as a double");
                     }

                     if (var7 != '0' && var7 != '.') {
                        break;
                     }
                  }
               }

               return var12;
            } else {
               var2 = var2.substring(0, var2.length() - 1);

               float var4;
               try {
                  var4 = Float.parseFloat(var2);
               } catch (NumberFormatException var9) {
                  throw new InternalCompilerException(var1.getLocation(), "SNO: parsing float literal \"" + var2 + "\": " + var9.getMessage(), var9);
               }

               if (Float.isInfinite(var4)) {
                  throw compileException(var1, "Value of float literal \"" + var2 + "\" is out of range");
               }

               if (Float.isNaN(var4)) {
                  throw new InternalCompilerException(var1.getLocation(), "SNO: parsing float literal \"" + var2 + "\" results in NaN");
               }

               if (var4 == 0.0F) {
                  for (int var5 = 0; var5 < var2.length(); var5++) {
                     char var6 = var2.charAt(var5);
                     if ("123456789".indexOf(var6) != -1) {
                        throw compileException(var1, "Literal \"" + var2 + "\" is too small to be represented as a float");
                     }

                     if (var6 != '0' && var6 != '.') {
                        break;
                     }
                  }
               }

               return var4;
            }
         }

         var2 = var2.substring(0, var3) + var2.substring(var3 + 1);
      }
   }

   private boolean getConstantValue2(Java.BooleanLiteral var1) {
      if (var1.value == "true") {
         return true;
      } else if (var1.value == "false") {
         return false;
      } else {
         throw new InternalCompilerException(var1.getLocation(), var1.value);
      }
   }

   private char getConstantValue2(Java.CharacterLiteral var1) throws CompileException {
      String var2 = var1.value;
      var2 = var2.substring(1, var2.length() - 1);
      var2 = unescape(var2, var1.getLocation());
      if (var2.isEmpty()) {
         throw new CompileException("Empty character literal", var1.getLocation());
      } else if (var2.length() > 1) {
         throw new CompileException("Invalid character literal " + var1.value, var1.getLocation());
      } else {
         return Character.valueOf(var2.charAt(0));
      }
   }

   private String getConstantValue2(Java.StringLiteral var1) throws CompileException {
      String var2 = var1.value;
      var2 = var2.substring(1, var2.length() - 1);
      return unescape(var2, var1.getLocation());
   }

   private String getConstantValue2(Java.TextBlock var1) throws CompileException {
      int var2 = Integer.MAX_VALUE;

      try {
         BufferedReader var3 = new BufferedReader(new StringReader(var1.value));
         var3.readLine();

         while (true) {
            String var4 = var3.readLine();
            if (var4 == null) {
               break;
            }

            assert var4 != null : "String \"" + var1.value + "\": Trailing \"\"\" missing";

            for (int var5 = 0; var5 < var2; var5++) {
               if (var5 >= var4.length() || !Character.isWhitespace(var4.charAt(var5))) {
                  var2 = var5;
                  break;
               }
            }
         }
      } catch (IOException var9) {
         throw new AssertionError(var9);
      }

      StringBuilder var10 = new StringBuilder();

      try {
         BufferedReader var11 = new BufferedReader(new StringReader(var1.value));
         var11.readLine();

         while (true) {
            String var12 = var11.readLine();
            assert var12 != null;
            var12 = var12.substring(var2);
            boolean var6 = false;
            if (var12.endsWith("\"\"\"")) {
               var12 = var12.substring(0, var12.length() - 3);
               var6 = true;
            }

            label60: {
               for (int var7 = var12.length() - 1; var7 != -1; var7--) {
                  if (!Character.isWhitespace(var12.charAt(var7))) {
                     var12 = var12.substring(0, var7 + 1);
                     break label60;
                  }
               }

               var12 = "";
            }

            var12 = unescape(var12, var1.getLocation());
            var10.append(var12);
            if (var6) {
               return var10.toString();
            }

            var10.append('\n');
         }
      } catch (IOException var8) {
         throw new AssertionError(var8);
      }
   }

   @Nullable
   private Object getConstantValue2(Java.NullLiteral var1) {
      return null;
   }

   @Nullable
   private Object getConstantValue2(Java.SimpleConstant var1) {
      return var1.value;
   }

   private boolean generatesCode(Java.BlockStatement var1) throws CompileException {
      Boolean var2 = var1.accept(new Visitor.BlockStatementVisitor<Boolean, CompileException>() {
         public Boolean visitInitializer(Java.Initializer var1) throws CompileException {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitFieldDeclaration(Java.FieldDeclaration var1) throws CompileException {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitLabeledStatement(Java.LabeledStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitBlock(Java.Block var1) throws CompileException {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitExpressionStatement(Java.ExpressionStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitIfStatement(Java.IfStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitForStatement(Java.ForStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitForEachStatement(Java.ForEachStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitWhileStatement(Java.WhileStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitTryStatement(Java.TryStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitSwitchStatement(Java.SwitchStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitSynchronizedStatement(Java.SynchronizedStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitDoStatement(Java.DoStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitReturnStatement(Java.ReturnStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitThrowStatement(Java.ThrowStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitBreakStatement(Java.BreakStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitContinueStatement(Java.ContinueStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitAssertStatement(Java.AssertStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitEmptyStatement(Java.EmptyStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }

         public Boolean visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) {
            return UnitCompiler.this.generatesCode2(var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   private boolean generatesCode2(Java.BlockStatement var1) {
      return true;
   }

   private boolean generatesCode2(Java.AssertStatement var1) {
      return true;
   }

   private boolean generatesCode2(Java.EmptyStatement var1) {
      return false;
   }

   private boolean generatesCode2(Java.LocalClassDeclarationStatement var1) {
      return false;
   }

   private boolean generatesCode2(Java.Initializer var1) throws CompileException {
      return this.generatesCode(var1.block);
   }

   private boolean generatesCode2(List<Java.BlockStatement> var1) throws CompileException {
      for (Java.BlockStatement var3 : var1) {
         if (this.generatesCode(var3)) {
            return true;
         }
      }

      return false;
   }

   private boolean generatesCode2(Java.Block var1) throws CompileException {
      return this.generatesCode2(var1.statements);
   }

   private boolean generatesCode2(Java.FieldDeclaration var1) throws CompileException {
      for (Java.VariableDeclarator var5 : var1.variableDeclarators) {
         if (this.getNonConstantFinalInitializer(var1, var5) != null) {
            return true;
         }
      }

      return false;
   }

   private void leave(Java.BlockStatement var1) throws CompileException {
      Visitor.BlockStatementVisitor var2 = new Visitor.BlockStatementVisitor<Void, CompileException>() {
         @Nullable
         public Void visitInitializer(Java.Initializer var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitFieldDeclaration(Java.FieldDeclaration var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitLabeledStatement(Java.LabeledStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitBlock(Java.Block var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitExpressionStatement(Java.ExpressionStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitIfStatement(Java.IfStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitForStatement(Java.ForStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitForEachStatement(Java.ForEachStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitWhileStatement(Java.WhileStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitTryStatement(Java.TryStatement var1) throws CompileException {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitSwitchStatement(Java.SwitchStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitSynchronizedStatement(Java.SynchronizedStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitDoStatement(Java.DoStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitReturnStatement(Java.ReturnStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitThrowStatement(Java.ThrowStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitBreakStatement(Java.BreakStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitContinueStatement(Java.ContinueStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitAssertStatement(Java.AssertStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitEmptyStatement(Java.EmptyStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }

         @Nullable
         public Void visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) {
            UnitCompiler.this.leave2(var1);
            return null;
         }
      };
      var1.accept(var2);
   }

   private void leave2(Java.BlockStatement var1) {
   }

   private void leave2(Java.SynchronizedStatement var1) {
      this.load(var1, this.iClassLoader.TYPE_java_lang_Object, var1.monitorLvIndex);
      this.monitorexit(var1);
   }

   private void leave2(Java.TryStatement var1) throws CompileException {
      Java.Block var2 = var1.finallY;
      if (var2 != null) {
         this.getCodeContext().saveLocalVariables();

         try {
            if (!this.compile(var2)) {
               return;
            }
         } finally {
            this.getCodeContext().restoreLocalVariables();
         }
      }
   }

   private void compileSet(Java.Lvalue var1) throws CompileException {
      var1.accept(new Visitor.LvalueVisitor<Void, CompileException>() {
         @Nullable
         public Void visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
            UnitCompiler.this.compileSet2(var1);
            return null;
         }

         @Nullable
         public Void visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
            UnitCompiler.this.compileSet2(var1);
            return null;
         }

         @Nullable
         public Void visitFieldAccess(Java.FieldAccess var1) throws CompileException {
            UnitCompiler.this.compileSet2(var1);
            return null;
         }

         @Nullable
         public Void visitFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
            UnitCompiler.this.compileSet2(var1);
            return null;
         }

         @Nullable
         public Void visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
            UnitCompiler.this.compileSet2(var1);
            return null;
         }

         @Nullable
         public Void visitLocalVariableAccess(Java.LocalVariableAccess var1) {
            UnitCompiler.this.compileSet2(var1);
            return null;
         }

         @Nullable
         public Void visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
            UnitCompiler.this.compileSet2(var1);
            return null;
         }
      });
   }

   private void compileSet2(Java.AmbiguousName var1) throws CompileException {
      this.compileSet(this.toLvalueOrCompileException(this.reclassify(var1)));
   }

   private void compileSet2(Java.LocalVariableAccess var1) {
      this.store(var1, var1.localVariable);
   }

   private void compileSet2(Java.FieldAccess var1) throws CompileException {
      this.checkAccessible(var1.field, var1.getEnclosingScope(), var1.getLocation());
      this.putfield(var1, var1.field);
   }

   private void compileSet2(Java.ArrayAccessExpression var1) throws CompileException {
      this.arraystore(var1, this.getType(var1));
   }

   private void compileSet2(Java.FieldAccessExpression var1) throws CompileException {
      this.compileSet(this.toLvalueOrCompileException(this.determineValue(var1)));
   }

   private void compileSet2(Java.SuperclassFieldAccessExpression var1) throws CompileException {
      this.determineValue(var1);
      this.compileSet(this.toLvalueOrCompileException(this.determineValue(var1)));
   }

   private void compileSet2(Java.ParenthesizedExpression var1) throws CompileException {
      this.compileSet(this.toLvalueOrCompileException(var1.value));
   }

   private IType getType(Java.Atom var1) throws CompileException {
      IType var2 = var1.accept(new Visitor.AtomVisitor<IType, CompileException>() {
         public IType visitPackage(Java.Package var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         @Nullable
         public IType visitType(Java.Type var1) throws CompileException {
            return UnitCompiler.this.getType(var1);
         }

         @Nullable
         public IType visitRvalue(Java.Rvalue var1) throws CompileException {
            return UnitCompiler.this.getType(var1);
         }

         @Nullable
         public IType visitConstructorInvocation(Java.ConstructorInvocation var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   private static IClass rawTypeOf(IType var0) {
      while (var0 instanceof IParameterizedType) {
         var0 = ((IParameterizedType)var0).getRawType();
      }

      assert var0 instanceof IClass;
      return (IClass)var0;
   }

   private static IClass[] rawTypesOf(IType[] var0) {
      IClass[] var1 = new IClass[var0.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = rawTypeOf(var0[var2]);
      }

      return var1;
   }

   private IClass getRawType(Java.Type var1) throws CompileException {
      return rawTypeOf(this.getType(var1));
   }

   private IType getType(Java.Type var1) throws CompileException {
      IType var2 = var1.accept(new Visitor.TypeVisitor<IType, CompileException>() {
         public IType visitArrayType(Java.ArrayType var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitPrimitiveType(Java.PrimitiveType var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitReferenceType(Java.ReferenceType var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitRvalueMemberType(Java.RvalueMemberType var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitSimpleType(Java.SimpleType var1) {
            return UnitCompiler.this.getType2(var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   private IType[] getTypes(Java.Type[] var1) throws CompileException {
      IType[] var2 = new IType[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.getType(var1[var3]);
      }

      return var2;
   }

   private IType getType(Java.Rvalue var1) throws CompileException {
      IType var2 = var1.accept(new Visitor.RvalueVisitor<IType, CompileException>() {
         @Nullable
         public IType visitLvalue(Java.Lvalue var1) throws CompileException {
            return UnitCompiler.this.getType(var1);
         }

         public IType visitArrayLength(Java.ArrayLength var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitAssignment(Java.Assignment var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitUnaryOperation(Java.UnaryOperation var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitBinaryOperation(Java.BinaryOperation var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitCast(Java.Cast var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitClassLiteral(Java.ClassLiteral var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitConditionalExpression(Java.ConditionalExpression var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitCrement(Java.Crement var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitInstanceof(Java.Instanceof var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitMethodInvocation(Java.MethodInvocation var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitIntegerLiteral(Java.IntegerLiteral var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitFloatingPointLiteral(Java.FloatingPointLiteral var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitBooleanLiteral(Java.BooleanLiteral var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitCharacterLiteral(Java.CharacterLiteral var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitStringLiteral(Java.StringLiteral var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitTextBlock(Java.TextBlock var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitNullLiteral(Java.NullLiteral var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitSimpleConstant(Java.SimpleConstant var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitNewArray(Java.NewArray var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitNewInitializedArray(Java.NewInitializedArray var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitNewClassInstance(Java.NewClassInstance var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitParameterAccess(Java.ParameterAccess var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitQualifiedThisReference(Java.QualifiedThisReference var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitThisReference(Java.ThisReference var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitLambdaExpression(Java.LambdaExpression var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitMethodReference(Java.MethodReference var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitArrayCreationReference(Java.ArrayCreationReference var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   private IType getType(Java.Lvalue var1) throws CompileException {
      IType var2 = var1.accept(new Visitor.LvalueVisitor<IType, CompileException>() {
         public IType visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitFieldAccess(Java.FieldAccess var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitLocalVariableAccess(Java.LocalVariableAccess var1) {
            return UnitCompiler.this.getType2(var1);
         }

         public IType visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
            return UnitCompiler.this.getType2(var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   private IClass getType2(Java.ConstructorInvocation var1) throws CompileException {
      this.compileError("Explicit constructor invocation not allowed here", var1.getLocation());
      return this.iClassLoader.TYPE_java_lang_Object;
   }

   private IType getType2(Java.SimpleType var1) {
      return var1.iType;
   }

   private IClass getType2(Java.PrimitiveType var1) {
      switch (var1.primitive) {
         case VOID:
            return IClass.VOID;
         case BYTE:
            return IClass.BYTE;
         case SHORT:
            return IClass.SHORT;
         case CHAR:
            return IClass.CHAR;
         case INT:
            return IClass.INT;
         case LONG:
            return IClass.LONG;
         case FLOAT:
            return IClass.FLOAT;
         case DOUBLE:
            return IClass.DOUBLE;
         case BOOLEAN:
            return IClass.BOOLEAN;
         default:
            throw new InternalCompilerException(var1.getLocation(), "Invalid primitive " + var1.primitive);
      }
   }

   private IType getType2(Java.ReferenceType var1) throws CompileException {
      String[] var2 = var1.identifiers;
      IType var3 = this.getReferenceType(var1.getLocation(), var1.getEnclosingScope(), var2, var2.length, var1.typeArguments);
      if (var3 == null) {
         this.compileError("Reference type \"" + var1 + "\" not found", var1.getLocation());
         return this.iClassLoader.TYPE_java_lang_Object;
      } else {
         return var3;
      }
   }

   @Nullable
   private IType getReferenceType(Location var1, Java.Scope var2, String[] var3, int var4, @Nullable Java.TypeArgument[] var5) throws CompileException {
      if (var4 == 1) {
         return this.getReferenceType(var1, var3[0], var5, var2);
      }

      String var6 = Java.join(var3, ".", 0, var4);
      IClass var7 = this.findTypeByName(var1, var6);
      if (var7 != null) {
         return var7;
      }

      if (var4 >= 2) {
         IType var9 = this.getReferenceType(var1, var2, var3, var4 - 1, new Java.TypeArgument[0]);
         if (var9 != null) {
            String var10 = var3[var4 - 1];
            IClass var8 = this.findMemberType(var9, var10, var5, var1);
            if (var8 == null) {
               this.compileError("\"" + var9 + "\" declares no member type \"" + var10 + "\"", var1);
               return this.iClassLoader.TYPE_java_lang_Object;
            }

            return var8;
         }
      }

      return null;
   }

   private IType getReferenceType(Location var1, String var2, @Nullable Java.TypeArgument[] var3, Java.Scope var4) throws CompileException {
      if ("var".equals(var2)) {
         this.compileError("Local variable type inference NYI", var1);
         return this.iClassLoader.TYPE_java_lang_Object;
      }

      for (Java.Scope var5 = var4; !(var5 instanceof Java.CompilationUnit); var5 = var5.getEnclosingScope()) {
         if (var5 instanceof Java.MethodDeclarator) {
            Java.MethodDeclarator var6 = (Java.MethodDeclarator)var5;
            Java.TypeParameter[] var7 = var6.getOptionalTypeParameters();
            if (var7 != null) {
               for (Java.TypeParameter var11 : var7) {
                  if (var11.name.equals(var2)) {
                     Java.ReferenceType[] var13 = var11.bound;
                     IType[] var12;
                     if (var13 == null) {
                        var12 = new IType[]{this.iClassLoader.TYPE_java_lang_Object};
                     } else {
                        var12 = new IType[var13.length];

                        for (int var14 = 0; var14 < var12.length; var14++) {
                           var12[var14] = this.getType(var13[var14]);
                        }
                     }

                     return var12[0];
                  }
               }
            }
         }
      }

      for (Java.Scope var16 = var4; !(var16 instanceof Java.CompilationUnit); var16 = var16.getEnclosingScope()) {
         if (var16 instanceof Java.NamedTypeDeclaration) {
            Java.NamedTypeDeclaration var17 = (Java.NamedTypeDeclaration)var16;
            Java.TypeParameter[] var18 = var17.getOptionalTypeParameters();
            if (var18 != null) {
               for (Java.TypeParameter var22 : var18) {
                  if (var22.name.equals(var2)) {
                     Java.ReferenceType[] var24 = var22.bound;
                     IClass[] var23;
                     if (var24 == null) {
                        var23 = new IClass[]{this.iClassLoader.TYPE_java_lang_Object};
                     } else {
                        var23 = new IClass[var24.length];

                        for (int var25 = 0; var25 < var23.length; var25++) {
                           var23[var25] = this.getType(var24[var25]);
                        }
                     }

                     return var23[0];
                  }
               }
            }
         }
      }

      try {
         return this.getRawReferenceType(var1, var2, var4);
      } catch (CompileException var15) {
         throw new CompileException(var15.getMessage(), var1, var15);
      }
   }

   private IType typeArgumentToIType(Java.TypeArgument var1) throws CompileException {
      if (var1 instanceof Java.ReferenceType) {
         return this.getType((Java.ReferenceType)var1);
      } else if (var1 instanceof Java.Wildcard) {
         Java.Wildcard var2 = (Java.Wildcard)var1;
         final IType var3 = var2.bounds == 1 ? this.getType(var2.referenceType) : this.iClassLoader.TYPE_java_lang_Object;
         final IType var4 = var2.bounds == 2 ? this.getType(var2.referenceType) : null;
         return new IWildcardType() {
            @Override
            public IType getUpperBound() {
               return var3;
            }

            @Nullable
            @Override
            public IType getLowerBound() {
               return var4;
            }

            @Override
            public String toString() {
               String var1x = "?";
               if (var3 != UnitCompiler.this.iClassLoader.TYPE_java_lang_Object) {
                  var1x = var1x + " extends " + var3;
               }

               if (var4 != null) {
                  var1x = var1x + " super " + var4;
               }

               return var1x;
            }
         };
      } else if (var1 instanceof Java.ArrayType) {
         return this.iClassLoader.TYPE_java_lang_Object;
      } else {
         throw new AssertionError(var1.getClass() + ": " + var1);
      }
   }

   private IClass getRawReferenceType(Location var1, String var2, Java.Scope var3) throws CompileException {
      Java.LocalClassDeclaration var4 = findLocalClassDeclaration(var3, var2);
      if (var4 != null) {
         return this.resolve(var4);
      }

      for (Java.Scope var14 = var3; !(var14 instanceof Java.CompilationUnit); var14 = var14.getEnclosingScope()) {
         if (var14 instanceof Java.NamedTypeDeclaration) {
            Java.NamedTypeDeclaration var5 = (Java.NamedTypeDeclaration)var14;
            if (var5.getName().equals(var2)) {
               return this.resolve((Java.NamedTypeDeclaration)var14);
            }
         }

         if (var14 instanceof Java.TypeDeclaration) {
            IClass var17 = this.findMemberType(this.resolve((Java.AbstractTypeDeclaration)var14), var2, null, var1);
            if (var17 != null) {
               return var17;
            }
         }
      }

      IClass var15 = this.importSingleType(var2, var1);
      if (var15 != null) {
         return var15;
      }

      Java.Scope var18 = var3;

      while (!(var18 instanceof Java.CompilationUnit)) {
         var18 = var18.getEnclosingScope();
      }

      Java.CompilationUnit var16 = (Java.CompilationUnit)var18;
      Java.PackageMemberTypeDeclaration var19 = var16.getPackageMemberTypeDeclaration(var2);
      if (var19 != null) {
         return this.resolve(var19);
      }

      Java.PackageDeclaration var20 = var16.packageDeclaration;
      String var6 = var20 == null ? null : var20.packageName;
      String var7 = var6 == null ? var2 : var6 + "." + var2;
      IClass var8 = this.findTypeByName(var1, var7);
      if (var8 != null) {
         return var8;
      }

      IClass var21 = this.importTypeOnDemand(var2, var1);
      if (var21 != null) {
         return var21;
      }

      IClass var22 = this.importSingleType(var2, var1);
      if (var22 != null) {
         if (!this.isAccessible(var22, var3)) {
            this.compileError("Member type \"" + var2 + "\" is not accessible", var1);
         }

         return var22;
      } else {
         IClass var23 = null;

         for (IClass var29 : Iterables.filterByClass(this.importSingleStatic(var2), IClass.class)) {
            if (var23 != null && var29 != var23) {
               this.compileError("Ambiguous static member type import: \"" + var23.toString() + "\" vs. \"" + var29 + "\"");
            }

            var23 = var29;
         }

         if (var23 != null) {
            return var23;
         }

         Iterator var24 = Iterables.filterByClass(this.importStaticOnDemand(var2).iterator(), IClass.class);
         if (var24.hasNext()) {
            return (IClass)var24.next();
         }

         IClass var25 = this.findTypeByName(var1, var2);
         if (var25 != null) {
            return var25;
         }

         for (Java.Scope var26 = var3; !(var26 instanceof Java.CompilationUnit); var26 = var26.getEnclosingScope()) {
            if (var26 instanceof Java.AnonymousClassDeclaration) {
               Java.AnonymousClassDeclaration var28 = (Java.AnonymousClassDeclaration)var26;
               Java.Type var30 = var28.baseType;
               if (var30 instanceof Java.ReferenceType) {
                  Java.TypeArgument[] var31 = ((Java.ReferenceType)var30).typeArguments;
                  if (var31 != null) {
                     for (Java.TypeArgument var12 : var31) {
                        if (var12 instanceof Java.ReferenceType) {
                           String[] var13 = ((Java.ReferenceType)var12).identifiers;
                           if (var13.length == 1 && var13[0].equals(var2)) {
                              return this.iClassLoader.TYPE_java_lang_Object;
                           }
                        }
                     }
                  }
               }
            }
         }

         this.compileError("Cannot determine simple type name \"" + var2 + "\"", var1);
         return this.iClassLoader.TYPE_java_lang_Object;
      }
   }

   private List<Object> importStaticOnDemand(String var1) throws CompileException {
      ArrayList var2 = new ArrayList();

      for (Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var4 : Iterables.filterByClass(
         this.abstractCompilationUnit.importDeclarations, Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration.class
      )) {
         IClass var5 = this.findTypeByFullyQualifiedName(var4.getLocation(), var4.identifiers);
         if (var5 == null) {
            this.compileError("Could not load \"" + Java.join(var4.identifiers, ".") + "\"", var4.getLocation());
         } else {
            this.importStatic(var5, var1, var2, var4.getLocation());
         }
      }

      return var2;
   }

   private IClass getType2(Java.RvalueMemberType var1) throws CompileException {
      IType var2 = this.getType(var1.rvalue);
      IClass var3 = this.findMemberType(var2, var1.identifier, null, var1.getLocation());
      if (var3 == null) {
         this.compileError("\"" + var2 + "\" has no member type \"" + var1.identifier + "\"", var1.getLocation());
         return this.iClassLoader.TYPE_java_lang_Object;
      } else {
         return var3;
      }
   }

   private IClass getType2(Java.ArrayType var1) throws CompileException {
      return this.iClassLoader.getArrayIClass(this.getRawType(var1.componentType));
   }

   private IType getType2(Java.AmbiguousName var1) throws CompileException {
      return this.getType(this.reclassify(var1));
   }

   private IClass getType2(Java.Package var1) throws CompileException {
      this.compileError("Unknown variable or type \"" + var1.name + "\"", var1.getLocation());
      return this.iClassLoader.TYPE_java_lang_Object;
   }

   private IType getType2(Java.LocalVariableAccess var1) {
      return var1.localVariable.type;
   }

   private IType getType2(Java.FieldAccess var1) throws CompileException {
      return var1.field.getType();
   }

   private IClass getType2(Java.ArrayLength var1) {
      return IClass.INT;
   }

   private IClass getType2(Java.ThisReference var1) throws CompileException {
      return this.getIClass(var1);
   }

   private IClass getType2(Java.LambdaExpression var1) throws CompileException {
      throw compileException(var1, "Compilation of lambda expression NYI");
   }

   private IClass getType2(Java.MethodReference var1) throws CompileException {
      throw compileException(var1, "Compilation of method reference NYI");
   }

   private IClass getType2(Java.ClassInstanceCreationReference var1) throws CompileException {
      throw compileException(var1, "Compilation of class instance creation reference NYI");
   }

   private IClass getType2(Java.ArrayCreationReference var1) throws CompileException {
      throw compileException(var1, "Compilation of array creation reference NYI");
   }

   private IType getType2(Java.QualifiedThisReference var1) throws CompileException {
      return this.getTargetIType(var1);
   }

   private IClass getType2(Java.ClassLiteral var1) {
      return this.iClassLoader.TYPE_java_lang_Class;
   }

   private IType getType2(Java.Assignment var1) throws CompileException {
      return this.getType(var1.lhs);
   }

   private IType getType2(Java.ConditionalExpression var1) throws CompileException {
      IType var2 = this.getType(var1.mhs);
      IType var3 = this.getType(var1.rhs);
      if (var2 == var3) {
         return var2;
      }

      if (this.isUnboxingConvertible(var2) == var3) {
         return var3;
      }

      if (this.isUnboxingConvertible(var3) == var2) {
         return var2;
      }

      if (this.getConstantValue(var1.mhs) == null && !isPrimitive(var3)) {
         return var3;
      }

      if (this.getConstantValue(var1.mhs) == null && this.isBoxingConvertible(var3) != null) {
         IClass var7 = this.isBoxingConvertible(var3);
         assert var7 != null;
         return var7;
      }

      if (!isPrimitive(var2) && this.getConstantValue(var1.rhs) == null) {
         return var2;
      }

      if (this.isBoxingConvertible(var2) != null && this.getConstantValue(var1.rhs) == null) {
         IClass var6 = this.isBoxingConvertible(var2);
         assert var6 != null;
         return var6;
      }

      if (this.isConvertibleToPrimitiveNumeric(var2) && this.isConvertibleToPrimitiveNumeric(var3)) {
         if (var2 != IClass.BYTE && var2 != this.iClassLoader.TYPE_java_lang_Byte || var3 != IClass.SHORT && var3 != this.iClassLoader.TYPE_java_lang_Short) {
            if (var3 != IClass.BYTE && var3 != this.iClassLoader.TYPE_java_lang_Byte || var2 != IClass.SHORT && var2 != this.iClassLoader.TYPE_java_lang_Short) {
               Object var4 = this.getConstantValue(var1.rhs);
               if ((var2 == IClass.BYTE || var2 == IClass.SHORT || var2 == IClass.CHAR)
                  && var4 != null
                  && this.constantAssignmentConversion(var1.rhs, var4, var2) != null) {
                  return var2;
               } else {
                  Object var5 = this.getConstantValue(var1.mhs);
                  if ((var3 == IClass.BYTE || var3 == IClass.SHORT || var3 == IClass.CHAR)
                     && var5 != null
                     && this.constantAssignmentConversion(var1.mhs, var5, var3) != null) {
                     return var3;
                  } else if (var2 == IClass.INT && var3 == IClass.BYTE && isByteConstant(var5) != null) {
                     var1.mhs.constantValue = isByteConstant(var5);
                     return IClass.BYTE;
                  } else if (var3 == IClass.INT && var2 == IClass.BYTE && isByteConstant(var4) != null) {
                     var1.rhs.constantValue = isByteConstant(var4);
                     return IClass.BYTE;
                  } else {
                     return this.binaryNumericPromotionType(var1, this.getUnboxedType(var2), this.getUnboxedType(var3));
                  }
               }
            } else {
               return IClass.SHORT;
            }
         } else {
            return IClass.SHORT;
         }
      } else if (isPrimitive(var2) && isPrimitive(var3)) {
         this.compileError("Incompatible expression types \"" + var2 + "\" and \"" + var3 + "\"", var1.getLocation());
         return this.iClassLoader.TYPE_java_lang_Object;
      } else {
         return this.commonSupertype(var2, var3);
      }
   }

   private IType getType2(Java.Crement var1) throws CompileException {
      return this.getType(var1.operand);
   }

   private IType getType2(Java.ArrayAccessExpression var1) throws CompileException {
      IType var2 = getComponentType(this.getType(var1.lhs));
      assert var2 != null : "null component type for " + var1;
      return var2;
   }

   private IType getType2(Java.FieldAccessExpression var1) throws CompileException {
      this.determineValue(var1);
      return this.getType(this.determineValue(var1));
   }

   private IType getType2(Java.SuperclassFieldAccessExpression var1) throws CompileException {
      this.determineValue(var1);
      return this.getType(this.determineValue(var1));
   }

   private IClass getType2(Java.UnaryOperation var1) throws CompileException {
      if (var1.operator == "!") {
         return IClass.BOOLEAN;
      } else if (var1.operator != "+" && var1.operator != "-" && var1.operator != "~") {
         this.compileError("Unexpected operator \"" + var1.operator + "\"", var1.getLocation());
         return IClass.BOOLEAN;
      } else {
         return this.unaryNumericPromotionType(var1, this.getUnboxedType(this.getType(var1.operand)));
      }
   }

   private IClass getType2(Java.Instanceof var1) {
      return IClass.BOOLEAN;
   }

   private IType getType2(Java.BinaryOperation var1) throws CompileException {
      if (var1.operator != "||"
         && var1.operator != "&&"
         && var1.operator != "=="
         && var1.operator != "!="
         && var1.operator != "<"
         && var1.operator != ">"
         && var1.operator != "<="
         && var1.operator != ">=") {
         if (var1.operator != "|" && var1.operator != "^" && var1.operator != "&") {
            if (var1.operator != "*" && var1.operator != "/" && var1.operator != "%" && var1.operator != "+" && var1.operator != "-") {
               if (var1.operator != "<<" && var1.operator != ">>" && var1.operator != ">>>") {
                  this.compileError("Unexpected operator \"" + var1.operator + "\"", var1.getLocation());
                  return this.iClassLoader.TYPE_java_lang_Object;
               } else {
                  IType var7 = this.getType(var1.lhs);
                  return this.unaryNumericPromotionType(var1, var7);
               }
            } else {
               IClassLoader var6 = this.iClassLoader;
               Iterator var3 = var1.unrollLeftAssociation();
               IType var4 = this.getType((Java.Rvalue)var3.next());
               if (var1.operator == "+" && var4 == var6.TYPE_java_lang_String) {
                  return var6.TYPE_java_lang_String;
               }

               var4 = this.getUnboxedType(var4);

               do {
                  IType var5 = this.getUnboxedType(this.getType((Java.Rvalue)var3.next()));
                  if (var1.operator == "+" && var5 == var6.TYPE_java_lang_String) {
                     return var6.TYPE_java_lang_String;
                  }

                  var4 = this.binaryNumericPromotionType(var1, var4, var5);
               } while (var3.hasNext());

               return var4;
            }
         } else {
            IType var2 = this.getType(var1.lhs);
            return var2 != IClass.BOOLEAN && var2 != this.iClassLoader.TYPE_java_lang_Boolean
               ? this.binaryNumericPromotionType(var1, var2, this.getType(var1.rhs))
               : IClass.BOOLEAN;
         }
      } else {
         return IClass.BOOLEAN;
      }
   }

   private IType getUnboxedType(IType var1) {
      IClass var2 = this.isUnboxingConvertible(var1);
      return var2 != null ? var2 : var1;
   }

   private IType getType2(Java.Cast var1) throws CompileException {
      return this.getType(var1.targetType);
   }

   private IType getType2(Java.ParenthesizedExpression var1) throws CompileException {
      return this.getType(var1.value);
   }

   private IClass getType2(Java.MethodInvocation var1) throws CompileException {
      IClass.IMethod var2 = var1.iMethod != null ? var1.iMethod : (var1.iMethod = this.findIMethod(var1));
      return var2.getReturnType();
   }

   private IClass getType2(Java.SuperclassMethodInvocation var1) throws CompileException {
      return this.findIMethod(var1).getReturnType();
   }

   private IType getType2(Java.NewClassInstance var1) throws CompileException {
      if (var1.iType != null) {
         return var1.iType;
      }

      assert var1.type != null;
      return var1.iType = this.getType(var1.type);
   }

   private IClass getType2(Java.NewAnonymousClassInstance var1) {
      return this.resolve(var1.anonymousClassDeclaration);
   }

   private IType getType2(Java.ParameterAccess var1) throws CompileException {
      return this.getLocalVariable(var1.formalParameter).type;
   }

   private IClass getType2(Java.NewArray var1) throws CompileException {
      return this.iClassLoader.getArrayIClass(rawTypeOf(this.getType(var1.type)), var1.dimExprs.length + var1.dims);
   }

   private IType getType2(Java.NewInitializedArray var1) throws CompileException {
      IType var2 = var1.arrayType != null ? this.getType(var1.arrayType) : var1.arrayIClass;
      assert var2 != null;
      return var2;
   }

   private IClass getType2(Java.IntegerLiteral var1) {
      String var2 = var1.value;
      char var3 = var2.charAt(var2.length() - 1);
      return var3 != 'l' && var3 != 'L' ? IClass.INT : IClass.LONG;
   }

   private IClass getType2(Java.FloatingPointLiteral var1) {
      String var2 = var1.value;
      char var3 = var2.charAt(var2.length() - 1);
      return var3 != 'f' && var3 != 'F' ? IClass.DOUBLE : IClass.FLOAT;
   }

   private IClass getType2(Java.BooleanLiteral var1) {
      return IClass.BOOLEAN;
   }

   private IClass getType2(Java.CharacterLiteral var1) {
      return IClass.CHAR;
   }

   private IClass getType2(Java.StringLiteral var1) {
      return this.iClassLoader.TYPE_java_lang_String;
   }

   private IClass getType2(Java.TextBlock var1) {
      return this.iClassLoader.TYPE_java_lang_String;
   }

   private IClass getType2(Java.NullLiteral var1) {
      return IClass.NULL;
   }

   private IClass getType2(Java.SimpleConstant var1) {
      Object var2 = var1.value;
      if (var2 instanceof Byte) {
         return IClass.BYTE;
      } else if (var2 instanceof Short) {
         return IClass.SHORT;
      } else if (var2 instanceof Integer) {
         return IClass.INT;
      } else if (var2 instanceof Long) {
         return IClass.LONG;
      } else if (var2 instanceof Float) {
         return IClass.FLOAT;
      } else if (var2 instanceof Double) {
         return IClass.DOUBLE;
      } else if (var2 instanceof Boolean) {
         return IClass.BOOLEAN;
      } else if (var2 instanceof Character) {
         return IClass.CHAR;
      } else if (var2 instanceof String) {
         return this.iClassLoader.TYPE_java_lang_String;
      } else if (var2 == null) {
         return IClass.NULL;
      } else {
         throw new InternalCompilerException(var1.getLocation(), "Invalid SimpleLiteral value type \"" + var2.getClass() + "\"");
      }
   }

   private boolean isType(Java.Atom var1) throws CompileException {
      Boolean var2 = var1.accept(new Visitor.AtomVisitor<Boolean, CompileException>() {
         public Boolean visitPackage(Java.Package var1) {
            return UnitCompiler.this.isType2(var1);
         }

         @Nullable
         public Boolean visitType(Java.Type var1) {
            return var1.accept(new Visitor.TypeVisitor<Boolean, RuntimeException>() {
               public Boolean visitArrayType(Java.ArrayType var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitPrimitiveType(Java.PrimitiveType var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitReferenceType(Java.ReferenceType var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitRvalueMemberType(Java.RvalueMemberType var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitSimpleType(Java.SimpleType var1) {
                  return UnitCompiler.this.isType2(var1);
               }
            });
         }

         @Nullable
         public Boolean visitRvalue(Java.Rvalue var1) throws CompileException {
            return var1.accept(new Visitor.RvalueVisitor<Boolean, CompileException>() {
               @Nullable
               public Boolean visitLvalue(Java.Lvalue var1) throws CompileException {
                  return var1.accept(new Visitor.LvalueVisitor<Boolean, CompileException>() {
                     public Boolean visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
                        return UnitCompiler.this.isType2(var1);
                     }

                     public Boolean visitArrayAccessExpression(Java.ArrayAccessExpression var1) {
                        return UnitCompiler.this.isType2(var1);
                     }

                     public Boolean visitFieldAccess(Java.FieldAccess var1) {
                        return UnitCompiler.this.isType2(var1);
                     }

                     public Boolean visitFieldAccessExpression(Java.FieldAccessExpression var1) {
                        return UnitCompiler.this.isType2(var1);
                     }

                     public Boolean visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) {
                        return UnitCompiler.this.isType2(var1);
                     }

                     public Boolean visitLocalVariableAccess(Java.LocalVariableAccess var1) {
                        return UnitCompiler.this.isType2(var1);
                     }

                     public Boolean visitParenthesizedExpression(Java.ParenthesizedExpression var1) {
                        return UnitCompiler.this.isType2(var1);
                     }
                  });
               }

               public Boolean visitArrayLength(Java.ArrayLength var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitAssignment(Java.Assignment var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitUnaryOperation(Java.UnaryOperation var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitBinaryOperation(Java.BinaryOperation var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitCast(Java.Cast var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitClassLiteral(Java.ClassLiteral var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitConditionalExpression(Java.ConditionalExpression var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitCrement(Java.Crement var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitInstanceof(Java.Instanceof var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitMethodInvocation(Java.MethodInvocation var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitIntegerLiteral(Java.IntegerLiteral var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitFloatingPointLiteral(Java.FloatingPointLiteral var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitBooleanLiteral(Java.BooleanLiteral var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitCharacterLiteral(Java.CharacterLiteral var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitStringLiteral(Java.StringLiteral var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitTextBlock(Java.TextBlock var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitNullLiteral(Java.NullLiteral var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitSimpleConstant(Java.SimpleConstant var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitNewArray(Java.NewArray var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitNewInitializedArray(Java.NewInitializedArray var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitNewClassInstance(Java.NewClassInstance var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitParameterAccess(Java.ParameterAccess var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitQualifiedThisReference(Java.QualifiedThisReference var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitThisReference(Java.ThisReference var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitLambdaExpression(Java.LambdaExpression var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitMethodReference(Java.MethodReference var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) {
                  return UnitCompiler.this.isType2(var1);
               }

               public Boolean visitArrayCreationReference(Java.ArrayCreationReference var1) {
                  return UnitCompiler.this.isType2(var1);
               }
            });
         }

         @Nullable
         public Boolean visitConstructorInvocation(Java.ConstructorInvocation var1) {
            return false;
         }
      });
      assert var2 != null;
      return var2;
   }

   private boolean isType2(Java.Atom var1) {
      return var1 instanceof Java.Type;
   }

   private boolean isType2(Java.AmbiguousName var1) throws CompileException {
      return this.isType(this.reclassify(var1));
   }

   private boolean isAccessible(IClass.IMember var1, Java.Scope var2) throws CompileException {
      IClass var3 = var1.getDeclaringIClass();
      return this.isAccessible(var3, var2) && this.isAccessible(var3, var1.getAccess(), var2);
   }

   private void checkAccessible(IClass.IMember var1, Java.Scope var2, Location var3) throws CompileException {
      IClass var4 = var1.getDeclaringIClass();
      this.checkAccessible(var4, var2, var3);
      this.checkMemberAccessible(var4, var1, var2, var3);
   }

   private boolean isAccessible(IClass var1, Access var2, Java.Scope var3) throws CompileException {
      return null == this.internalCheckAccessible(var1, var2, var3);
   }

   private void checkMemberAccessible(IClass var1, IClass.IMember var2, Java.Scope var3, Location var4) throws CompileException {
      String var5 = this.internalCheckAccessible(var1, var2.getAccess(), var3);
      if (var5 != null) {
         this.compileError(var2.toString() + ": " + var5, var4);
      }
   }

   @Nullable
   private String internalCheckAccessible(IClass var1, Access var2, Java.Scope var3) throws CompileException {
      if (var2 == Access.PUBLIC) {
         return null;
      }

      IClass var4 = null;

      for (Java.Scope var5 = var3; !(var5 instanceof Java.CompilationUnit); var5 = var5.getEnclosingScope()) {
         if (var5 instanceof Java.TypeDeclaration) {
            var4 = this.resolve((Java.TypeDeclaration)var5);
            break;
         }
      }

      if (var4 == var1) {
         return null;
      }

      if (var4 != null && !this.options.contains(JaninoOption.PRIVATE_MEMBERS_OF_ENCLOSING_AND_ENCLOSED_TYPES_INACCESSIBLE)) {
         IClass var8 = var1;

         for (IClass var6 = var1.getDeclaringIClass(); var6 != null; var6 = var6.getDeclaringIClass()) {
            var8 = var6;
         }

         IClass var10 = var4;

         for (IClass var7 = var4.getDeclaringIClass(); var7 != null; var7 = var7.getDeclaringIClass()) {
            var10 = var7;
         }

         if (var8 == var10) {
            return null;
         }
      }

      if (var2 == Access.PRIVATE) {
         return "Private member cannot be accessed from type \"" + var4 + "\".";
      }

      if (var4 != null && Descriptor.areInSamePackage(var1.getDescriptor(), var4.getDescriptor())) {
         return null;
      }

      if (var2 == Access.DEFAULT) {
         return "Member with \"package\" access cannot be accessed from type \"" + var4 + "\".";
      }

      IClass var9 = var4;

      do {
         assert var9 != null;
         if (var1.isAssignableFrom(var9)) {
            return null;
         }

         var9 = var9.getOuterIClass();
      } while (var9 != null);

      return "Protected member cannot be accessed from type \""
         + var4
         + "\", which is neither declared in the same package as nor is a subclass of \""
         + var1
         + "\".";
   }

   private boolean isAccessible(IClass var1, Java.Scope var2) throws CompileException {
      return null == this.internalCheckAccessible(var1, var2);
   }

   private void checkAccessible(IClass var1, Java.Scope var2, Location var3) throws CompileException {
      String var4 = this.internalCheckAccessible(var1, var2);
      if (var4 != null) {
         this.compileError(var4, var3);
      }
   }

   @Nullable
   private String internalCheckAccessible(IClass var1, Java.Scope var2) throws CompileException {
      IClass var3 = var1.getDeclaringIClass();
      if (var3 != null) {
         return this.internalCheckAccessible(var3, var1.getAccess(), var2);
      }

      if (var1.getAccess() == Access.PUBLIC) {
         return null;
      }

      if (var1.getAccess() != Access.DEFAULT) {
         throw new InternalCompilerException("\"" + var1 + "\" has unexpected access \"" + var1.getAccess() + "\"");
      }

      Java.Scope var5 = var2;

      IClass var4;
      while (true) {
         if (var5 instanceof Java.TypeDeclaration) {
            var4 = this.resolve((Java.TypeDeclaration)var5);
            break;
         }

         if (var5 instanceof Java.EnclosingScopeOfTypeDeclaration) {
            var4 = this.resolve(((Java.EnclosingScopeOfTypeDeclaration)var5).typeDeclaration);
            break;
         }

         var5 = var5.getEnclosingScope();
      }

      String var7 = Descriptor.getPackageName(var1.getDescriptor());
      String var6 = Descriptor.getPackageName(var4.getDescriptor());
      return (var7 == null ? var6 == null : var7.equals(var6)) ? null : "\"" + var1 + "\" is inaccessible from this package";
   }

   private Java.Type toTypeOrCompileException(Java.Atom var1) throws CompileException {
      Java.Type var2 = var1.toType();
      if (var2 == null) {
         this.compileError("Expression \"" + var1.toString() + "\" is not a type", var1.getLocation());
         return new Java.SimpleType(var1.getLocation(), this.iClassLoader.TYPE_java_lang_Object);
      } else {
         return var2;
      }
   }

   private Java.Rvalue toRvalueOrCompileException(Java.Atom var1) throws CompileException {
      Java.Rvalue var2 = var1.toRvalue();
      if (var2 == null) {
         this.compileError("Expression \"" + var1.toString() + "\" is not an rvalue", var1.getLocation());
         return new Java.StringLiteral(var1.getLocation(), "\"X\"");
      } else {
         return var2;
      }
   }

   private Java.Lvalue toLvalueOrCompileException(final Java.Atom var1) throws CompileException {
      Java.Lvalue var2 = var1.toLvalue();
      if (var2 == null) {
         this.compileError("Expression \"" + var1.toString() + "\" is not an lvalue", var1.getLocation());
         return new Java.Lvalue(var1.getLocation()) {
            @Nullable
            @Override
            public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1x) {
               return null;
            }

            @Override
            public String toString() {
               return var1.toString();
            }
         };
      } else {
         return var2;
      }
   }

   void assignSyntheticParametersToSyntheticFields(Java.ConstructorDeclarator var1) throws CompileException {
      for (IClass.IField var3 : var1.getDeclaringClass().syntheticFields.values()) {
         Java.LocalVariable var4 = var1.syntheticParameters.get(var3.getName());
         if (var4 == null) {
            throw new InternalCompilerException(var1.getLocation(), "SNO: Synthetic parameter for synthetic field \"" + var3.getName() + "\" not found");
         }

         Java.ExpressionStatement var5 = new Java.ExpressionStatement(
            new Java.Assignment(
               var1.getLocation(),
               new Java.FieldAccess(var1.getLocation(), new Java.ThisReference(var1.getLocation()), var3),
               "=",
               new Java.LocalVariableAccess(var1.getLocation(), var4)
            )
         );
         var5.setEnclosingScope(var1);
         this.compile(var5);
      }
   }

   void initializeInstanceVariablesAndInvokeInstanceInitializers(Java.ConstructorDeclarator var1) throws CompileException {
      List var2 = var1.getDeclaringClass().fieldDeclarationsAndInitializers;

      for (int var3 = 0; var3 < var2.size(); var3++) {
         Java.BlockStatement var4 = (Java.BlockStatement)var2.get(var3);
         if ((!(var4 instanceof Java.Initializer) || !((Java.Initializer)var4).isStatic())
            && (!(var4 instanceof Java.FieldDeclaration) || !((Java.FieldDeclaration)var4).isStatic())
            && !this.compile(var4)) {
            this.compileError("Instance variable declarator or instance initializer does not complete normally", var4.getLocation());
         }
      }
   }

   private void leaveStatements(Java.Scope var1, Java.Scope var2) throws CompileException {
      Java.Scope var3 = null;

      for (Java.Scope var4 = var1; var4 != var2; var4 = var4.getEnclosingScope()) {
         if (var4 instanceof Java.BlockStatement && (!(var4 instanceof Java.TryStatement) || ((Java.TryStatement)var4).finallY != var3)) {
            this.leave((Java.BlockStatement)var4);
         }

         var3 = var4;
      }
   }

   private IType compileArithmeticBinaryOperation(Java.Locatable var1, IType var2, String var3, Java.Rvalue var4) throws CompileException {
      return this.compileArithmeticOperation(var1, var2, Arrays.asList(var4).iterator(), var3);
   }

   private IType compileArithmeticOperation(Java.Locatable var1, @Nullable IType var2, Iterator<Java.Rvalue> var3, String var4) throws CompileException {
      if (var4 == "+" && var2 == this.iClassLoader.TYPE_java_lang_String) {
         assert var2 != null;
         return this.compileStringConcatenation(var1, var2, (Java.Rvalue)var3.next(), var3);
      }

      IType var5 = var2 == null ? this.compileGetValue((Java.Rvalue)var3.next()) : var2;
      if (var4 != "|" && var4 != "^" && var4 != "&") {
         if (var4 != "*" && var4 != "/" && var4 != "%" && var4 != "+" && var4 != "-") {
            if (var4 != "<<" && var4 != ">>" && var4 != ">>>") {
               throw new InternalCompilerException(var1.getLocation(), "Unexpected operator \"" + var4 + "\"");
            }

            while (var3.hasNext()) {
               Java.Rvalue var10 = (Java.Rvalue)var3.next();
               var5 = this.unaryNumericPromotion(var10, var5);
               IType var12 = this.compileGetValue(var10);
               IClass var15 = this.unaryNumericPromotion(var10, var12);
               if (var15 != IClass.INT) {
                  if (var15 == IClass.LONG) {
                     this.l2i(var10);
                  } else {
                     this.compileError("Shift distance of type \"" + var12 + "\" is not allowed", var1.getLocation());
                  }
               }

               this.shift(var10, var4);
            }

            return var5;
         } else {
            while (var3.hasNext()) {
               Java.Rvalue var9 = (Java.Rvalue)var3.next();
               if (var4 == "+" && (var5 == this.iClassLoader.TYPE_java_lang_String || this.getType(var9) == this.iClassLoader.TYPE_java_lang_String)) {
                  return this.compileStringConcatenation(var1, var5, var9, var3);
               }

               IType var11 = this.getType(var9);
               IClass var14 = this.binaryNumericPromotionType(var9, this.getUnboxedType(var5), this.getUnboxedType(var11));
               this.numericPromotion(var9, this.convertToPrimitiveNumericType(var9, var5), var14);
               this.compileGetValue(var9);
               this.numericPromotion(var9, this.convertToPrimitiveNumericType(var9, var11), var14);
               this.mulDivRemAddSub(var9, var4);
               var5 = var14;
            }

            return var5;
         }
      } else {
         while (var3.hasNext()) {
            Java.Rvalue var6 = (Java.Rvalue)var3.next();
            IType var7 = this.getType(var6);
            if (this.isConvertibleToPrimitiveNumeric(var5) && this.isConvertibleToPrimitiveNumeric(var7)) {
               IClass var13 = this.binaryNumericPromotionType(var6, this.getUnboxedType(var5), this.getUnboxedType(var7));
               if (var13 != IClass.INT && var13 != IClass.LONG) {
                  throw new CompileException("Invalid operand type " + var13, var6.getLocation());
               }

               this.numericPromotion(var6, this.convertToPrimitiveNumericType(var6, var5), var13);
               this.compileGetValue(var6);
               this.numericPromotion(var6, this.convertToPrimitiveNumericType(var6, var7), var13);
               this.andOrXor(var6, var4);
               var5 = var13;
            } else if ((var5 == IClass.BOOLEAN || this.getUnboxedType(var5) == IClass.BOOLEAN)
               && (var7 == IClass.BOOLEAN || this.getUnboxedType(var7) == IClass.BOOLEAN)) {
               IClassLoader var8 = this.iClassLoader;
               if (var5 == var8.TYPE_java_lang_Boolean) {
                  this.unboxingConversion(var1, var8.TYPE_java_lang_Boolean, IClass.BOOLEAN);
               }

               this.compileGetValue(var6);
               if (var7 == var8.TYPE_java_lang_Boolean) {
                  this.unboxingConversion(var1, var8.TYPE_java_lang_Boolean, IClass.BOOLEAN);
               }

               this.andOrXor(var6, var4);
               var5 = IClass.BOOLEAN;
            } else {
               this.compileError("Operator \"" + var4 + "\" not defined on types \"" + var5 + "\" and \"" + var7 + "\"", var1.getLocation());
               var5 = IClass.INT;
            }
         }

         return var5;
      }
   }

   private IClass compileStringConcatenation(Java.Locatable var1, IType var2, Java.Rvalue var3, Iterator<Java.Rvalue> var4) throws CompileException {
      this.stringConversion(var1, var2);
      ArrayList var5 = new ArrayList();
      Java.Rvalue var6 = var3;

      while (var6 != null) {
         Object var7 = this.getConstantValue(var6);
         if (var7 == NOT_CONSTANT) {
            var5.add(var6);
            var6 = var4.hasNext() ? (Java.Rvalue)var4.next() : null;
         } else {
            if (var4.hasNext()) {
               var6 = (Java.Rvalue)var4.next();
               Object var8 = this.getConstantValue(var6);
               if (var8 != NOT_CONSTANT) {
                  StringBuilder var9 = new StringBuilder(String.valueOf(var7)).append(var8);

                  while (true) {
                     if (!var4.hasNext()) {
                        var6 = null;
                        break;
                     }

                     var6 = (Java.Rvalue)var4.next();
                     Object var10 = this.getConstantValue(var6);
                     if (var10 == NOT_CONSTANT) {
                        break;
                     }

                     var9.append(var10);
                  }

                  var7 = var9.toString();
               }
            } else {
               var6 = null;
            }

            for (String var11 : makeUtf8Able(String.valueOf(var7))) {
               var5.add(new Java.SimpleConstant(var1.getLocation(), var11));
            }
         }
      }

      if (var5.size() > 2) {
         this.neW(var1, this.iClassLoader.TYPE_java_lang_StringBuilder);
         this.dupx(var1);
         this.swap(var1);
         this.invokeConstructor(var1, this.iClassLoader.CTOR_java_lang_StringBuilder__java_lang_String);
         this.getCodeContext().popUninitializedVariableOperand();
         this.getCodeContext().pushObjectOperand("Ljava/lang/StringBuilder;");

         for (Java.Rvalue var15 : var5) {
            IType var17 = this.compileGetValue(var15);
            this.invokeMethod(
               var1,
               var17 == IClass.BYTE
                  ? this.iClassLoader.METH_java_lang_StringBuilder__append__int
                  : (
                     var17 == IClass.SHORT
                        ? this.iClassLoader.METH_java_lang_StringBuilder__append__int
                        : (
                           var17 == IClass.INT
                              ? this.iClassLoader.METH_java_lang_StringBuilder__append__int
                              : (
                                 var17 == IClass.LONG
                                    ? this.iClassLoader.METH_java_lang_StringBuilder__append__long
                                    : (
                                       var17 == IClass.FLOAT
                                          ? this.iClassLoader.METH_java_lang_StringBuilder__append__float
                                          : (
                                             var17 == IClass.DOUBLE
                                                ? this.iClassLoader.METH_java_lang_StringBuilder__append__double
                                                : (
                                                   var17 == IClass.CHAR
                                                      ? this.iClassLoader.METH_java_lang_StringBuilder__append__char
                                                      : (
                                                         var17 == IClass.BOOLEAN
                                                            ? this.iClassLoader.METH_java_lang_StringBuilder__append__boolean
                                                            : this.iClassLoader.METH_java_lang_StringBuilder__append__java_lang_Object
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
         }

         this.invokeMethod(var1, this.iClassLoader.METH_java_lang_StringBuilder__toString);
         return this.iClassLoader.TYPE_java_lang_String;
      } else {
         for (Java.Rvalue var14 : var5) {
            this.stringConversion(var14, this.compileGetValue(var14));
            this.invokeMethod(var1, this.iClassLoader.METH_java_lang_String__concat__java_lang_String);
         }

         return this.iClassLoader.TYPE_java_lang_String;
      }
   }

   private void stringConversion(Java.Locatable var1, IType var2) throws CompileException {
      IClass var3 = rawTypeOf(var2);
      this.invokeMethod(
         var1,
         var3 == IClass.BYTE
            ? this.iClassLoader.METH_java_lang_String__valueOf__int
            : (
               var3 == IClass.SHORT
                  ? this.iClassLoader.METH_java_lang_String__valueOf__int
                  : (
                     var3 == IClass.INT
                        ? this.iClassLoader.METH_java_lang_String__valueOf__int
                        : (
                           var3 == IClass.LONG
                              ? this.iClassLoader.METH_java_lang_String__valueOf__long
                              : (
                                 var3 == IClass.FLOAT
                                    ? this.iClassLoader.METH_java_lang_String__valueOf__float
                                    : (
                                       var3 == IClass.DOUBLE
                                          ? this.iClassLoader.METH_java_lang_String__valueOf__double
                                          : (
                                             var3 == IClass.CHAR
                                                ? this.iClassLoader.METH_java_lang_String__valueOf__char
                                                : (
                                                   var3 == IClass.BOOLEAN
                                                      ? this.iClassLoader.METH_java_lang_String__valueOf__boolean
                                                      : this.iClassLoader.METH_java_lang_String__valueOf__java_lang_Object
                                                )
                                          )
                                    )
                              )
                        )
                  )
            )
      );
   }

   private void invokeConstructor(Java.Locatable var1, Java.Scope var2, @Nullable Java.Rvalue var3, IType var4, Java.Rvalue[] var5) throws CompileException {
      IClass var6 = rawTypeOf(var4);
      IClass.IConstructor[] var7 = var6.getDeclaredIConstructors();
      if (var7.length == 0) {
         throw new InternalCompilerException(var1.getLocation(), "SNO: Target class \"" + var6.getDescriptor() + "\" has no constructors");
      }

      IClass.IConstructor var8 = (IClass.IConstructor)this.findMostSpecificIInvocable(var1, var7, var5, var2);
      IClass[] var9 = var8.getThrownExceptions();

      for (IClass var13 : var9) {
         this.checkThrownException(var1, var13, var2);
      }

      if (var2 instanceof Java.FieldDeclaration && var2.getEnclosingScope() instanceof Java.EnumDeclaration) {
         Java.FieldDeclaration var32 = (Java.FieldDeclaration)var2;
         Java.EnumDeclaration var37 = (Java.EnumDeclaration)var32.getEnclosingScope();
         if (var32.variableDeclarators.length == 1) {
            String var41 = var32.variableDeclarators[0].name;
            int var44 = 0;

            for (Java.EnumConstant var15 : var37.getConstants()) {
               if (var41.equals(var15.name)) {
                  this.consT(var1, var41);
                  this.consT(var1, var44);
                  break;
               }

               var44++;
            }
         }
      }

      if (var3 != null) {
         IClass var33 = var6.getOuterIClass();
         if (var33 != null) {
            IType var38 = this.compileGetValue(var3);
            if (!isAssignableFrom(var33, var38)) {
               this.compileError("Type of enclosing instance (\"" + var38 + "\") is not assignable to \"" + var33 + "\"", var1.getLocation());
            }
         }
      }

      IClass.IField[] var34 = var6.getSyntheticIFields();
      Java.Scope var45 = var2;

      while (!(var45 instanceof Java.TypeBodyDeclaration)) {
         var45 = var45.getEnclosingScope();
      }

      Java.TypeBodyDeclaration var39 = (Java.TypeBodyDeclaration)var45;
      Java.TypeDeclaration var42 = var39.getDeclaringType();
      if (!(var42 instanceof Java.AbstractClassDeclaration) && var34.length > 0) {
         throw new InternalCompilerException(var1.getLocation(), "SNO: Target class has synthetic fields");
      }

      if (var42 instanceof Java.AbstractClassDeclaration) {
         Java.AbstractClassDeclaration var46 = (Java.AbstractClassDeclaration)var42;

         for (IClass.IField var17 : var34) {
            if (var17.getName().startsWith("val$")) {
               IClass.IField var18 = var46.syntheticFields.get(var17.getName());
               if (var18 != null) {
                  if (var39 instanceof Java.MethodDeclarator) {
                     this.load(var1, this.resolve(var46), 0);
                     this.getfield(var1, var18);
                  } else if (var39 instanceof Java.ConstructorDeclarator) {
                     Java.ConstructorDeclarator var55 = (Java.ConstructorDeclarator)var39;
                     Java.LocalVariable var56 = var55.syntheticParameters.get(var17.getName());
                     if (var56 == null) {
                        this.compileError(
                           "Compiler limitation: Constructor cannot access local variable \""
                              + var17.getName().substring(4)
                              + "\" declared in an enclosing block because none of the methods accesses it. As a workaround, declare a dummy method that accesses the local variable.",
                           var1.getLocation()
                        );
                        this.consT(var1, (Object)null);
                     } else {
                        this.load(var1, var56);
                     }
                  } else {
                     if (!(var39 instanceof Java.FieldDeclaration)) {
                        throw new AssertionError(var39);
                     }

                     this.compileError(
                        "Compiler limitation: Field initializers cannot access local variable \""
                           + var17.getName().substring(4)
                           + "\" declared in an enclosing block because none of the methods accesses it. As a workaround, declare a dummy method that accesses the local variable.",
                        var1.getLocation()
                     );
                     this.consT(var1, (Object)null);
                  }
               } else {
                  String var19 = var17.getName().substring(4);
                  Java.Scope var21 = var2;

                  Java.LocalVariable var20;
                  label179:
                  while (true) {
                     if (!(var21 instanceof Java.BlockStatement)) {
                        while (!(var21 instanceof Java.FunctionDeclarator)) {
                           var21 = var21.getEnclosingScope();
                        }

                        Java.FunctionDeclarator var57 = (Java.FunctionDeclarator)var21;

                        for (Java.FunctionDeclarator.FormalParameter var62 : var57.formalParameters.parameters) {
                           if (var62.name.equals(var19)) {
                              var20 = this.getLocalVariable(var62);
                              break label179;
                           }
                        }

                        throw new InternalCompilerException(
                           var57.getLocation(),
                           "SNO: Synthetic field \"" + var17.getName() + "\" neither maps a synthetic field of an enclosing instance nor a local variable"
                        );
                     }

                     label170: {
                        Java.BlockStatement var22 = (Java.BlockStatement)var21;
                        Java.Scope var23 = var22.getEnclosingScope();
                        List var24;
                        if (var23 instanceof Java.Block) {
                           var24 = ((Java.Block)var23).statements;
                        } else {
                           if (!(var23 instanceof Java.FunctionDeclarator)) {
                              if (var23 instanceof Java.ForEachStatement) {
                                 Java.FunctionDeclarator.FormalParameter var60 = ((Java.ForEachStatement)var23).currentElement;
                                 if (var60.name.equals(var19)) {
                                    var20 = this.getLocalVariable(var60);
                                    break;
                                 }
                              }
                              break label170;
                           }

                           var24 = ((Java.FunctionDeclarator)var23).statements;
                        }

                        if (var24 != null) {
                           for (Java.BlockStatement var26 : var24) {
                              if (var26 == var22) {
                                 break;
                              }

                              if (var26 instanceof Java.LocalVariableDeclarationStatement) {
                                 Java.LocalVariableDeclarationStatement var27 = (Java.LocalVariableDeclarationStatement)var26;

                                 for (Java.VariableDeclarator var31 : var27.variableDeclarators) {
                                    if (var31.name.equals(var19)) {
                                       var20 = this.getLocalVariable(var27, var31);
                                       break label179;
                                    }
                                 }
                              }
                           }
                        }
                     }

                     var21 = var21.getEnclosingScope();
                  }

                  this.load(var1, var20);
               }
            }
         }
      }

      var34 = null;
      IClass[] var40 = var8.getParameterTypes();
      int var43 = var5.length;
      if (var8.isVarargs() && var8.argsNeedAdjust()) {
         Java.Rvalue[] var36 = new Java.Rvalue[var40.length];
         Java.Rvalue[] var47 = new Java.Rvalue[var43 - var40.length + 1];
         int var50 = 0;

         for (int var54 = var40.length - 1; var50 < var47.length; var54++) {
            var47[var50] = var5[var54];
            var50++;
         }

         for (int var51 = var40.length - 2; var51 >= 0; var51--) {
            var36[var51] = var5[var51];
         }

         Location var52 = (var47.length == 0 ? var1 : var47[var47.length - 1]).getLocation();
         var36[var36.length - 1] = new Java.NewInitializedArray(var52, var40[var40.length - 1], new Java.ArrayInitializer(var52, var47));
         var5 = var36;
      }

      for (int var48 = 0; var48 < var5.length; var48++) {
         this.assignmentConversion(var1, this.compileGetValue(var5[var48]), var40[var48], this.getConstantValue(var5[var48]));
      }

      this.invokeConstructor(var1, var8);
   }

   private IClass.IField[] compileFields(Java.FieldDeclaration var1) {
      IClass.IField[] var2 = new IClass.IField[var1.variableDeclarators.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         Java.VariableDeclarator var4 = var1.variableDeclarators[var3];
         var2[var3] = this.compileField(
            var1.getDeclaringType(),
            var1.getAnnotations(),
            var1.getAccess(),
            var1.isStatic(),
            var1.isFinal(),
            var1.type,
            var4.brackets,
            var4.name,
            var4.initializer
         );
      }

      return var2;
   }

   private IClass.IField compileField(
      final Java.TypeDeclaration var1,
      final Java.Annotation[] var2,
      final Access var3,
      final boolean var4,
      final boolean var5,
      final Java.Type var6,
      final int var7,
      final String var8,
      @Nullable final Java.ArrayInitializerOrRvalue var9
   ) {
      IClass var10003 = this.resolve(var1);
      Objects.requireNonNull(var10003);
      return new IClass.IField(var10003) {
         @Nullable
         private IClass.IAnnotation[] ias;

         {
            Objects.requireNonNull(var2x);
         }

         @Override
         public Access getAccess() {
            return var1 instanceof Java.InterfaceDeclaration ? Access.PUBLIC : var3;
         }

         @Override
         public IClass.IAnnotation[] getAnnotations() {
            if (this.ias != null) {
               return this.ias;
            }

            try {
               return this.ias = UnitCompiler.this.toIAnnotations(var2);
            } catch (CompileException var2x) {
               throw new InternalCompilerException(var1.getLocation(), null, var2x);
            }
         }

         @Override
         public boolean isStatic() {
            return var1 instanceof Java.InterfaceDeclaration || var4;
         }

         @Override
         public IClass getType() throws CompileException {
            return UnitCompiler.this.iClassLoader.getArrayIClass(UnitCompiler.this.getRawType(var6), var7);
         }

         @Override
         public String getName() {
            return var8;
         }

         @Nullable
         @Override
         public Object getConstantValue() throws CompileException {
            if (var5 && var9 != null) {
               Object var1x = UnitCompiler.this.getConstantValue(var9);
               if (var1x != UnitCompiler.NOT_CONSTANT) {
                  return UnitCompiler.this.constantAssignmentConversion(var9, var1x, this.getType());
               }
            }

            return UnitCompiler.NOT_CONSTANT;
         }
      };
   }

   @Nullable
   Java.ArrayInitializerOrRvalue getNonConstantFinalInitializer(Java.FieldDeclaration var1, Java.VariableDeclarator var2) throws CompileException {
      if (var2.initializer == null) {
         return null;
      } else {
         return var1.isStatic()
               && var1.isFinal()
               && var2.initializer instanceof Java.Rvalue
               && this.getConstantValue((Java.Rvalue)var2.initializer) != NOT_CONSTANT
            ? null
            : var2.initializer;
      }
   }

   private Java.Atom reclassify(Java.AmbiguousName var1) throws CompileException {
      return var1.reclassified != null
         ? var1.reclassified
         : (var1.reclassified = this.reclassifyName(var1.getLocation(), var1.getEnclosingScope(), var1.identifiers, var1.n));
   }

   private IClass.IAnnotation[] toIAnnotations(Java.Annotation[] var1) throws CompileException {
      IClass.IAnnotation[] var2 = new IClass.IAnnotation[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.toIAnnotation(var1[var3]);
      }

      return var2;
   }

   private IClass.IAnnotation toIAnnotation(Java.Annotation var1) throws CompileException {
      IClass.IAnnotation var2 = var1.accept(new Visitor.AnnotationVisitor<IClass.IAnnotation, CompileException>() {
         public IClass.IAnnotation visitMarkerAnnotation(Java.MarkerAnnotation var1) throws CompileException {
            return this.toIAnnotation(var1.type, new Java.ElementValuePair[0]);
         }

         public IClass.IAnnotation visitSingleElementAnnotation(Java.SingleElementAnnotation var1) throws CompileException {
            return this.toIAnnotation(var1.type, new Java.ElementValuePair[]{new Java.ElementValuePair("value", var1.elementValue)});
         }

         public IClass.IAnnotation visitNormalAnnotation(Java.NormalAnnotation var1) throws CompileException {
            return this.toIAnnotation(var1.type, var1.elementValuePairs);
         }

         private IClass.IAnnotation toIAnnotation(final Java.Type var1, Java.ElementValuePair[] var2x) throws CompileException {
            final HashMap var3 = new HashMap();

            for (Java.ElementValuePair var7 : var2x) {
               var3.put(var7.identifier, this.toObject(var7.elementValue));
            }

            return new IClass.IAnnotation() {
               @Override
               public Object getElementValue(String var1x) {
                  return var3.get(var1x);
               }

               @Override
               public IType getAnnotationType() throws CompileException {
                  return UnitCompiler.this.getType(var1);
               }
            };
         }

         private Object toObject(Java.ElementValue var1) throws CompileException {
            try {
               Object var2x = var1.accept(new Visitor.ElementValueVisitor<Object, CompileException>() {
                  @Override
                  public Object visitRvalue(Java.Rvalue var1) throws CompileException {
                     if (var1 instanceof Java.AmbiguousName) {
                        Java.AmbiguousName var2x = (Java.AmbiguousName)var1;
                        var1 = UnitCompiler.this.reclassify(var2x).toRvalueOrCompileException();
                     }

                     if (var1 instanceof Java.ClassLiteral) {
                        Java.ClassLiteral var5 = (Java.ClassLiteral)var1;
                        return UnitCompiler.this.getType(var5.type);
                     } else if (var1 instanceof Java.FieldAccess) {
                        Java.FieldAccess var4 = (Java.FieldAccess)var1;
                        return var4.field;
                     } else {
                        Object var3 = UnitCompiler.this.getConstantValue(var1);
                        if (var3 == null) {
                           UnitCompiler.this.compileError("Null value not allowed as an element value", var1.getLocation());
                           return 1;
                        } else if (var3 == UnitCompiler.NOT_CONSTANT) {
                           UnitCompiler.this.compileError("Element value is not a constant expression", var1.getLocation());
                           return 1;
                        } else {
                           return var3;
                        }
                     }
                  }

                  @Override
                  public Object visitAnnotation(Java.Annotation var1) throws CompileException {
                     return UnitCompiler.this.toIAnnotation(var1);
                  }

                  @Override
                  public Object visitElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws CompileException {
                     Object[] var2x = new Object[var1.elementValues.length];

                     for (int var3 = 0; var3 < var2x.length; var3++) {
                        var2x[var3] = toObject(var1.elementValues[var3]);
                     }

                     return var2x;
                  }
               });
               assert var2x != null;
               return var2x;
            } catch (Exception var3) {
               if (var3 instanceof CompileException) {
                  throw (CompileException)var3;
               } else {
                  throw new IllegalStateException(var3);
               }
            }
         }
      });
      assert var2 != null;
      return var2;
   }

   private Java.Atom reclassifyName(Location var1, Java.Scope var2, final String[] var3, int var4) throws CompileException {
      if (var4 == 1) {
         return this.reclassifyName(var1, var2, var3[0]);
      }

      Java.Atom var5 = this.reclassifyName(var1, var2, var3, var4 - 1);
      String var6 = var3[var4 - 1];
      LOGGER.log(Level.FINE, "lhs={0}", var5);
      if (var5 instanceof Java.Package) {
         String var15 = ((Java.Package)var5).name + '.' + var6;
         IClass var17 = this.findTypeByName(var1, var15);
         return var17 != null ? new Java.SimpleType(var1, var17) : new Java.Package(var1, var15);
      }

      if ("length".equals(var6) && isArray(this.getType(var5))) {
         Java.ArrayLength var14 = new Java.ArrayLength(var1, this.toRvalueOrCompileException(var5));
         if (!(var2 instanceof Java.BlockStatement)) {
            this.compileError("\".length\" only allowed in expression context");
            return var14;
         } else {
            var14.setEnclosingScope(var2);
            return var14;
         }
      } else {
         IType var7 = this.getType(var5);
         IClass.IField var8 = this.findIField(rawTypeOf(var7), var6, var1);
         if (var8 != null) {
            Java.FieldAccess var18 = new Java.FieldAccess(var1, var5, var8);
            var18.setEnclosingScope(var2);
            return var18;
         }

         IClass[] var16 = rawTypeOf(var7).getDeclaredIClasses();

         for (IClass var12 : var16) {
            String var13 = Descriptor.toClassName(var12.getDescriptor());
            var13 = var13.substring(var13.lastIndexOf(36) + 1);
            if (var13.equals(var6)) {
               return new Java.SimpleType(var1, var12);
            }
         }

         this.compileError("\"" + var6 + "\" is neither a method, a field, nor a member class of \"" + var7 + "\"", var1);
         return new Java.Atom(var1) {
            @Nullable
            @Override
            public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) {
               return null;
            }

            @Override
            public String toString() {
               return Java.join(var3, ".");
            }
         };
      }
   }

   @Nullable
   private IClass findTypeByName(Location var1, String var2) throws CompileException {
      IClass var3 = this.findClass(var2);
      if (var3 != null) {
         return var3;
      }

      try {
         return this.iClassLoader.loadIClass(Descriptor.fromClassName(var2));
      } catch (ClassNotFoundException var6) {
         Throwable var5 = var6.getCause();
         if (var5 instanceof CompileException) {
            throw (CompileException)var5;
         } else {
            throw new CompileException(var2, var1, var6);
         }
      }
   }

   private Java.Atom reclassifyName(Location var1, Java.Scope var2, String var3) throws CompileException {
      Java.TypeBodyDeclaration var4 = null;
      Java.AbstractTypeDeclaration var5 = null;
      Java.BlockStatement var7 = var2;

      while ((var7 instanceof Java.BlockStatement || var7 instanceof Java.CatchClause) && !(var7 instanceof Java.TypeBodyDeclaration)) {
         var7 = var7.getEnclosingScope();
      }

      if (var7 instanceof Java.TypeBodyDeclaration) {
         var4 = (Java.TypeBodyDeclaration)var7;
         var7 = var7.getEnclosingScope();
      }

      if (var7 instanceof Java.TypeDeclaration) {
         var5 = (Java.AbstractTypeDeclaration)var7;
         var7 = var7.getEnclosingScope();
      }

      while (!(var7 instanceof Java.CompilationUnit)) {
         var7 = var7.getEnclosingScope();
      }

      Java.CompilationUnit var6 = (Java.CompilationUnit)var7;
      var7 = var2;
      if (var7 instanceof Java.BlockStatement) {
         Java.BlockStatement var8 = (Java.BlockStatement)var7;
         Java.LocalVariable var9 = var8.findLocalVariable(var3);
         if (var9 != null) {
            Java.LocalVariableAccess var43 = new Java.LocalVariableAccess(var1, var9);
            var43.setEnclosingScope(var8);
            return var43;
         }

         var7 = var7.getEnclosingScope();
      }

      while (var7 instanceof Java.BlockStatement || var7 instanceof Java.CatchClause) {
         var7 = var7.getEnclosingScope();
      }

      if (var7 instanceof Java.FunctionDeclarator) {
         var7 = var7.getEnclosingScope();
      }

      if (var7 instanceof Java.InnerClassDeclaration) {
         Java.InnerClassDeclaration var20 = (Java.InnerClassDeclaration)var7;
         var7 = var7.getEnclosingScope();
         if (var7 instanceof Java.AnonymousClassDeclaration) {
            var7 = var7.getEnclosingScope();
         } else if (var7 instanceof Java.FieldDeclaration) {
            var7 = var7.getEnclosingScope().getEnclosingScope();
         }

         while (var7 instanceof Java.BlockStatement) {
            Java.LocalVariable var33 = ((Java.BlockStatement)var7).findLocalVariable(var3);
            if (var33 != null) {
               if (!var33.finaL) {
                  this.compileError("Cannot access non-final local variable \"" + var3 + "\" from inner class", var1);
               }

               IType var10 = var33.type;
               UnitCompiler.SimpleIField var11 = new UnitCompiler.SimpleIField(this.resolve(var20), "val$" + var3, rawTypeOf(var10));
               var20.defineSyntheticField(var11);
               Java.FieldAccess var12 = new Java.FieldAccess(var1, new Java.QualifiedThisReference(var1, new Java.SimpleType(var1, this.resolve(var20))), var11);
               var12.setEnclosingScope(var2);
               return var12;
            }

            var7 = var7.getEnclosingScope();

            while (var7 instanceof Java.BlockStatement) {
               var7 = var7.getEnclosingScope();
            }

            if (!(var7 instanceof Java.FunctionDeclarator)) {
               break;
            }

            var7 = var7.getEnclosingScope();
            if (!(var7 instanceof Java.InnerClassDeclaration)) {
               break;
            }

            var20 = (Java.InnerClassDeclaration)var7;
            var7 = var7.getEnclosingScope();
         }
      }

      var7 = null;

      for (Java.Scope var21 = var2; !(var21 instanceof Java.CompilationUnit); var21 = var21.getEnclosingScope()) {
         if (var21 instanceof Java.BlockStatement && var7 == null) {
            var7 = (Java.BlockStatement)var21;
         }

         if (var21 instanceof Java.TypeDeclaration) {
            Java.AbstractTypeDeclaration var34 = (Java.AbstractTypeDeclaration)var21;
            IClass var39 = this.resolve(var34);
            IClass.IField var44 = this.findIField(var39, var3, var1);
            if (var44 != null) {
               if (var44.isStatic()) {
                  this.warning(
                     "IASF",
                     "Implicit access to static field \""
                        + var3
                        + "\" of declaring class (better write \""
                        + var44.getDeclaringIClass()
                        + '.'
                        + var44.getName()
                        + "\")",
                     var1
                  );
               } else if (var44.getDeclaringIClass() == var39) {
                  this.warning(
                     "IANSF", "Implicit access to non-static field \"" + var3 + "\" of declaring class (better write \"this." + var44.getName() + "\")", var1
                  );
               } else {
                  this.warning(
                     "IANSFEI",
                     "Implicit access to non-static field \""
                        + var3
                        + "\" of enclosing instance (better write \""
                        + var44.getDeclaringIClass()
                        + ".this."
                        + var44.getName()
                        + "\")",
                     var1
                  );
               }

               assert var5 != null;
               Java.SimpleType var45 = new Java.SimpleType(var5.getLocation(), var39);
               Java.Atom var13;
               if (var4 == null) {
                  var13 = var45;
               } else if (var4 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var4).isStatic()) {
                  var13 = var45;
               } else if (var44.isStatic()) {
                  var13 = var45;
               } else {
                  var13 = new Java.QualifiedThisReference(var1, var45);
               }

               Java.FieldAccess var14 = new Java.FieldAccess(var1, var13, var44);
               var14.setEnclosingScope(var2);
               return var14;
            }
         }
      }

      for (IClass.IField var35 : Iterables.filterByClass(this.importSingleStatic(var3), IClass.IField.class)) {
         if (this.isAccessible(var35, var2)) {
            Java.FieldAccess var40 = new Java.FieldAccess(var1, new Java.SimpleType(var1, var35.getDeclaringIClass()), var35);
            var40.setEnclosingScope(var2);
            return var40;
         }
      }

      for (IClass.IField var36 : Iterables.filterByClass(this.importStaticOnDemand(var3), IClass.IField.class)) {
         if (this.isAccessible(var36, var2)) {
            Java.FieldAccess var41 = new Java.FieldAccess(var1, new Java.SimpleType(var1, var36.getDeclaringIClass()), var36);
            var41.setEnclosingScope(var2);
            return var41;
         }
      }

      if ("java".equals(var3)) {
         return new Java.Package(var1, var3);
      }

      IClass var24 = this.findTypeByName(var1, var3);
      if (var24 != null) {
         return new Java.SimpleType(var1, var24);
      }

      Java.LocalClassDeclaration var25 = findLocalClassDeclaration(var2, var3);
      if (var25 != null) {
         return new Java.SimpleType(var1, this.resolve(var25));
      }

      if (var5 != null) {
         var24 = this.findMemberType(this.resolve(var5), var3, null, var1);
         if (var24 != null) {
            return new Java.SimpleType(var1, var24);
         }
      }

      var24 = this.importSingleType(var3, var1);
      if (var24 != null) {
         return new Java.SimpleType(var1, var24);
      }

      Java.PackageMemberTypeDeclaration var28 = var6.getPackageMemberTypeDeclaration(var3);
      if (var28 != null) {
         return new Java.SimpleType(var1, this.resolve(var28));
      }

      Java.PackageDeclaration var29 = var6.packageDeclaration;
      String var37 = var29 == null ? var3 : var29.packageName + '.' + var3;
      IClass var42 = this.findTypeByName(var1, var37);
      if (var42 != null) {
         return new Java.SimpleType(var1, var42);
      }

      var24 = this.importTypeOnDemand(var3, var1);
      if (var24 != null) {
         return new Java.SimpleType(var1, var24);
      }

      Iterator var31 = Iterables.filterByClass(this.importSingleStatic(var3).iterator(), IClass.class);
      if (var31.hasNext()) {
         return new Java.SimpleType(var1, (IClass)var31.next());
      }

      for (IClass var38 : Iterables.filterByClass(this.importStaticOnDemand(var3), IClass.class)) {
         if (this.isAccessible(var38, var2)) {
            return new Java.SimpleType(var1, var38);
         }
      }

      return new Java.Package(var1, var3);
   }

   private List<Object> importSingleStatic(String var1) throws CompileException {
      ArrayList var2 = new ArrayList();

      for (Java.AbstractCompilationUnit.SingleStaticImportDeclaration var4 : Iterables.filterByClass(
         this.abstractCompilationUnit.importDeclarations, Java.AbstractCompilationUnit.SingleStaticImportDeclaration.class
      )) {
         if (var1.equals(last(var4.identifiers))) {
            IClass var5 = this.findTypeByName(var4.getLocation(), Java.join(allButLast(var4.identifiers), "."));
            if (var5 != null) {
               this.importStatic(var5, var1, var2, var4.getLocation());
            }
         }
      }

      return var2;
   }

   private void importStatic(IClass var1, String var2, Collection<Object> var3, Location var4) throws CompileException {
      for (IClass var8 : var1.findMemberType(var2)) {
         if (var8.getDeclaringIClass() == var1) {
            var3.add(var8);
         }
      }

      IClass.IField var9 = var1.getDeclaredIField(var2);
      if (var9 != null) {
         if (!var9.isStatic()) {
            this.compileError("Field \"" + var2 + "\" of \"" + var1 + "\" must be static", var4);
         }

         var3.add(var9);
      }

      for (IClass.IMethod var13 : var1.getDeclaredIMethods(var2)) {
         if (!var13.isStatic()) {
            this.compileError("method \"" + var13 + "\" of \"" + var1 + "\" must be static", var4);
         }

         var3.add(var13);
      }
   }

   private Java.Rvalue determineValue(Java.FieldAccessExpression var1) throws CompileException {
      if (var1.value != null) {
         return var1.value;
      }

      IType var2 = this.getType(var1.lhs);
      Java.Rvalue var3;
      if (var1.fieldName.equals("length") && isArray(var2)) {
         var3 = new Java.ArrayLength(var1.getLocation(), this.toRvalueOrCompileException(var1.lhs));
      } else {
         IClass.IField var4 = this.findIField(rawTypeOf(var2), var1.fieldName, var1.getLocation());
         if (var4 == null) {
            this.compileError("\"" + this.getType(var1.lhs).toString() + "\" has no field \"" + var1.fieldName + "\"", var1.getLocation());
            var3 = new Java.Rvalue(var1.getLocation()) {
               @Nullable
               @Override
               public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) {
                  return null;
               }

               @Override
               public String toString() {
                  return "???";
               }
            };
         } else {
            var3 = new Java.FieldAccess(var1.getLocation(), var1.lhs, var4);
         }
      }

      var3.setEnclosingScope(var1.getEnclosingScope());
      return var1.value = var3;
   }

   private Java.Rvalue determineValue(Java.SuperclassFieldAccessExpression var1) throws CompileException {
      if (var1.value != null) {
         return var1.value;
      }

      Java.ThisReference var3 = new Java.ThisReference(var1.getLocation());
      var3.setEnclosingScope(var1.getEnclosingScope());
      IType var4;
      if (var1.qualification != null) {
         var4 = this.getType(var1.qualification);
      } else {
         var4 = this.getType(var3);
      }

      IType var5 = getSuperclass(var4);
      if (var5 == null) {
         throw new CompileException("Cannot use \"super\" on \"" + var4 + "\"", var1.getLocation());
      }

      Java.Cast var2 = new Java.Cast(var1.getLocation(), new Java.SimpleType(var1.getLocation(), var5), var3);
      IClass.IField var7 = this.findIField(rawTypeOf(this.getType(var2)), var1.fieldName, var1.getLocation());
      Java.Rvalue var6;
      if (var7 == null) {
         this.compileError("Class has no field \"" + var1.fieldName + "\"", var1.getLocation());
         var6 = new Java.Rvalue(var1.getLocation()) {
            @Nullable
            @Override
            public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) {
               return null;
            }

            @Override
            public String toString() {
               return "???";
            }
         };
      } else {
         var6 = new Java.FieldAccess(var1.getLocation(), var2, var7);
      }

      var6.setEnclosingScope(var1.getEnclosingScope());
      return var1.value = var6;
   }

   public IClass.IMethod findIMethod(Java.MethodInvocation var1) throws CompileException {
      IClass.IMethod var2;
      label40: {
         Java.Atom var3 = var1.target;
         if (var3 == null) {
            for (Java.Scope var4 = var1.getEnclosingScope(); !(var4 instanceof Java.CompilationUnit); var4 = var4.getEnclosingScope()) {
               if (var4 instanceof Java.TypeDeclaration) {
                  Java.TypeDeclaration var5 = (Java.TypeDeclaration)var4;
                  var2 = this.findIMethod(this.resolve(var5), var1);
                  if (var2 != null) {
                     break label40;
                  }
               }
            }
         } else {
            var2 = this.findIMethod(this.getType(var3), var1);
            if (var2 != null) {
               break label40;
            }
         }

         IClass.IMethod[] var6 = Iterables.toArray(
            Iterables.filterByClass(this.importSingleStatic(var1.methodName), IClass.IMethod.class), IClass.IMethod.class
         );
         if (var6.length > 0) {
            var2 = (IClass.IMethod)this.findMostSpecificIInvocable(var1, var6, var1.arguments, var1.getEnclosingScope());
         } else {
            var6 = Iterables.toArray(Iterables.filterByClass(this.importStaticOnDemand(var1.methodName), IClass.IMethod.class), IClass.IMethod.class);
            if (var6.length <= 0) {
               this.compileError(
                  "A method named \"" + var1.methodName + "\" is not declared in any enclosing class nor any supertype, nor through a static import",
                  var1.getLocation()
               );
               return this.fakeIMethod(this.iClassLoader.TYPE_java_lang_Object, var1.methodName, var1.arguments);
            }

            var2 = (IClass.IMethod)this.findMostSpecificIInvocable(var1, var6, var1.arguments, var1.getEnclosingScope());
         }
      }

      assert var2 != null;
      this.checkThrownExceptions(var1, var2);
      return var2;
   }

   @Nullable
   private IClass.IMethod findIMethod(IType var1, Java.Invocation var2) throws CompileException {
      IClass var3 = rawTypeOf(var1);
      ArrayList var4 = new ArrayList();
      this.getIMethods(var3, var2.methodName, var4);
      if (var3.isInterface()) {
         IClass.IMethod[] var5 = this.iClassLoader.TYPE_java_lang_Object.getDeclaredIMethods(var2.methodName);

         for (IClass.IMethod var9 : var5) {
            if (!var9.isStatic() && var9.getAccess() == Access.PUBLIC) {
               var4.add(var9);
            }
         }
      }

      return var4.size() == 0
         ? null
         : (IClass.IMethod)this.findMostSpecificIInvocable(
            var2, (IClass.IMethod[])var4.toArray(new IClass.IMethod[var4.size()]), var2.arguments, var2.getEnclosingScope()
         );
   }

   private IClass.IMethod fakeIMethod(IClass var1, final String var2, Java.Rvalue[] var3) throws CompileException {
      final IClass[] var4 = new IClass[var3.length];

      for (int var5 = 0; var5 < var3.length; var5++) {
         var4[var5] = rawTypeOf(this.getType(var3[var5]));
      }

      Objects.requireNonNull(var1);
      return new IClass.IMethod(var1) {
         {
            Objects.requireNonNull(var2x);
         }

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
            return IClass.INT;
         }

         @Override
         public String getName() {
            return var2;
         }

         @Override
         public IClass[] getParameterTypes2() {
            return var4;
         }

         @Override
         public boolean isVarargs() {
            return false;
         }

         @Override
         public IClass[] getThrownExceptions2() {
            return new IClass[0];
         }
      };
   }

   public void getIMethods(IClass var1, String var2, List<IClass.IMethod> var3) throws CompileException {
      IClass.IMethod[] var4 = var1.getDeclaredIMethods(var2);

      for (IClass.IMethod var8 : var4) {
         var3.add(var8);
      }

      IClass var10 = var1.getSuperclass();
      if (var10 != null) {
         this.getIMethods(var10, var2, var3);
      }

      IClass[] var11 = var1.getInterfaces();

      for (IClass var9 : var11) {
         this.getIMethods(var9, var2, var3);
      }
   }

   public IClass.IMethod findIMethod(Java.SuperclassMethodInvocation var1) throws CompileException {
      Java.Scope var3 = var1.getEnclosingScope();

      while (true) {
         if (var3 instanceof Java.FunctionDeclarator) {
            Java.FunctionDeclarator var4 = (Java.FunctionDeclarator)var3;
            if (var4 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var4).isStatic()) {
               this.compileError("Superclass method cannot be invoked in static context", var1.getLocation());
            }
         }

         if (var3 instanceof Java.AbstractClassDeclaration) {
            Java.AbstractClassDeclaration var2 = (Java.AbstractClassDeclaration)var3;
            IClass var5 = this.resolve(var2).getSuperclass();
            if (var5 == null) {
               throw new CompileException("\"" + var2 + "\" has no superclass", var1.getLocation());
            }

            IClass.IMethod var6 = this.findIMethod(var5, var1);
            if (var6 == null) {
               this.compileError("Class \"" + var5 + "\" has no method named \"" + var1.methodName + "\"", var1.getLocation());
               return this.fakeIMethod(var5, var1.methodName, var1.arguments);
            }

            this.checkThrownExceptions(var1, var6);
            return var6;
         }

         var3 = var3.getEnclosingScope();
      }
   }

   private IClass.IInvocable findMostSpecificIInvocable(Java.Locatable var1, IClass.IInvocable[] var2, Java.Rvalue[] var3, Java.Scope var4) throws CompileException {
      final IClass[] var5 = new IClass[var3.length];

      for (int var6 = 0; var6 < var3.length; var6++) {
         var5[var6] = rawTypeOf(this.getType(var3[var6]));
      }

      IClass.IInvocable var9 = this.findMostSpecificIInvocable(var1, var2, var5, false, var4);
      if (var9 != null) {
         return var9;
      }

      var9 = this.findMostSpecificIInvocable(var1, var2, var5, true, var4);
      if (var9 != null) {
         return var9;
      }

      StringBuilder var7 = new StringBuilder("No applicable constructor/method found for ");
      if (var5.length == 0) {
         var7.append("zero actual parameters");
      } else {
         var7.append("actual parameters \"").append(var5[0]);

         for (int var8 = 1; var8 < var5.length; var8++) {
            var7.append(", ").append(var5[var8]);
         }

         var7.append("\"");
      }

      var7.append("; candidates are: \"").append(var2[0]).append('"');

      for (int var11 = 1; var11 < var2.length; var11++) {
         var7.append(", \"").append(var2[var11]).append('"');
      }

      this.compileError(var7.toString(), var1.getLocation());
      if (var2[0] instanceof IClass.IConstructor) {
         IClass var13 = var2[0].getDeclaringIClass();
         Objects.requireNonNull(var13);
         return new IClass.IConstructor(var13) {
            {
               Objects.requireNonNull(var2x);
            }

            @Override
            public boolean isVarargs() {
               return false;
            }

            @Override
            public IClass[] getParameterTypes2() {
               return var5;
            }

            @Override
            public Access getAccess() {
               return Access.PUBLIC;
            }

            @Override
            public IClass[] getThrownExceptions2() {
               return new IClass[0];
            }

            @Override
            public IClass.IAnnotation[] getAnnotations() {
               return new IClass.IAnnotation[0];
            }
         };
      } else if (var2[0] instanceof IClass.IMethod) {
         final String var12 = ((IClass.IMethod)var2[0]).getName();
         IClass var10003 = var2[0].getDeclaringIClass();
         Objects.requireNonNull(var10003);
         return new IClass.IMethod(var10003) {
            {
               Objects.requireNonNull(var2x);
            }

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
               return true;
            }

            @Override
            public boolean isAbstract() {
               return false;
            }

            @Override
            public IClass getReturnType() {
               return IClass.INT;
            }

            @Override
            public String getName() {
               return var12;
            }

            @Override
            public IClass[] getParameterTypes2() {
               return var5;
            }

            @Override
            public boolean isVarargs() {
               return false;
            }

            @Override
            public IClass[] getThrownExceptions2() {
               return new IClass[0];
            }
         };
      } else {
         return var2[0];
      }
   }

   @Nullable
   public IClass.IInvocable findMostSpecificIInvocable(Java.Locatable var1, IClass.IInvocable[] var2, IClass[] var3, boolean var4, Java.Scope var5) throws CompileException {
      if (LOGGER.isLoggable(Level.FINER)) {
         LOGGER.entering(null, "findMostSpecificIInvocable", new Object[]{var1, Arrays.toString(var2), Arrays.toString(var3), var4, var5});
      }

      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();

      label267:
      for (IClass.IInvocable var11 : var2) {
         boolean var12 = false;
         if (this.isAccessible(var11, var5)) {
            IClass[] var13 = var11.getParameterTypes();
            int var14 = var13.length;
            int var15 = var3.length;
            boolean var16 = var11.isVarargs();
            if (var16) {
               IClass var17 = var13[--var14].getComponentType();
               assert var17 != null;
               int var18 = var15 - 1;
               if (var14 == var18 && var3[var18].isArray() && this.isMethodInvocationConvertible(assertNonNull(var3[var18].getComponentType()), var17, var4)) {
                  var15--;
               } else {
                  int var19 = var18;

                  while (true) {
                     if (var19 < var14) {
                        var12 = true;
                        break;
                     }

                     LOGGER.log(Level.FINE, "{0} <=> {1}", new Object[]{var17, var3[var19]});
                     if (!this.isMethodInvocationConvertible(var3[var19], var17, var4)) {
                        var14++;
                        break;
                     }

                     var15--;
                     var19--;
                  }
               }
            }

            if (var14 == var15) {
               for (int var54 = 0; var54 < var15; var54++) {
                  LOGGER.log(Level.FINE, "{0}: {1} <=> {2}", new Object[]{var54, var13[var54], var3[var54]});
                  if (!this.isMethodInvocationConvertible(var3[var54], var13[var54], var4)) {
                     continue label267;
                  }
               }

               LOGGER.fine("Applicable!");
               if (var16) {
                  var11.setArgsNeedAdjust(var12);
                  var7.add(var11);
               } else {
                  var6.add(var11);
               }
            }
         }
      }

      if (var6.size() == 1) {
         return (IClass.IInvocable)var6.get(0);
      }

      if (var6.size() == 0 && !var7.isEmpty()) {
         var6 = var7;
         if (var6.size() == 1) {
            return (IClass.IInvocable)var6.get(0);
         }
      }

      if (var6.size() == 0) {
         return null;
      }

      ArrayList var23 = new ArrayList();

      for (IClass.IInvocable var27 : var6) {
         int var32 = 0;
         int var36 = 0;

         for (IClass.IInvocable var47 : var23) {
            if (var27.isMoreSpecificThan(var47)) {
               var32++;
            } else if (var27.isLessSpecificThan(var47)) {
               var36++;
            }
         }

         if (var32 == var23.size()) {
            var23.clear();
            var23.add(var27);
         } else if (var36 < var23.size()) {
            var23.add(var27);
         }

         LOGGER.log(Level.FINE, "maximallySpecificIInvocables={0}", var23);
      }

      if (var23.size() == 1) {
         return (IClass.IInvocable)var23.get(0);
      }

      if (var23.size() > 1 && var2[0] instanceof IClass.IMethod) {
         IClass.IMethod var25 = null;
         Iterator var28 = var23.iterator();
         final IClass.IMethod var33 = (IClass.IMethod)var28.next();
         final IClass[] var37 = var33.getParameterTypes();

         label222:
         while (true) {
            if (!var33.isAbstract() && !var33.getDeclaringIClass().isInterface()) {
               if (var25 == null) {
                  var25 = var33;
               } else {
                  IClass var42 = var33.getDeclaringIClass();
                  IClass var48 = var25.getDeclaringIClass();
                  if (var42 == var48) {
                     if (var33.getReturnType() == var25.getReturnType()) {
                        throw new InternalCompilerException(
                           var1.getLocation(), "Two non-abstract methods \"" + var33 + "\" have the same parameter types, declaring type and return type"
                        );
                     }

                     if (!this.isMethodInvocationConvertible(var25.getReturnType(), var33.getReturnType(), true)) {
                        if (!this.isMethodInvocationConvertible(var33.getReturnType(), var25.getReturnType(), true)) {
                           throw new InternalCompilerException(var1.getLocation(), "Incompatible return types");
                        }

                        var25 = var33;
                     }
                  } else if (!var42.isAssignableFrom(var48)) {
                     if (var48.isAssignableFrom(var42)) {
                        var25 = var33;
                     } else {
                        this.compileError("Ambiguous static method import: \"" + var25 + "\" vs. \"" + var33 + "\"");
                     }
                  }
               }
            }

            if (!var28.hasNext()) {
               if (var25 != null) {
                  return var25;
               }

               HashSet var31 = new HashSet();
               IClass[][] var34 = new IClass[var23.size()][];
               Iterator var38 = var23.iterator();

               for (int var44 = 0; var44 < var34.length; var44++) {
                  var34[var44] = ((IClass.IMethod)var38.next()).getThrownExceptions();
               }

               for (int var45 = 0; var45 < var34.length; var45++) {
                  label200:
                  for (IClass var55 : var34[var45]) {
                     for (int var56 = 0; var56 < var34.length; var56++) {
                        if (var56 != var45) {
                           IClass[] var57 = var34[var56];
                           int var20 = var57.length;
                           int var21 = 0;

                           while (true) {
                              if (var21 >= var20) {
                                 continue label200;
                              }

                              IClass var22 = var57[var21];
                              if (var22.isAssignableFrom(var55)) {
                                 break;
                              }

                              var21++;
                           }
                        }
                     }

                     var31.add(var55);
                  }
               }

               Iterator var39 = var23.iterator();
               IClass.IMethod var46 = (IClass.IMethod)var39.next();

               while (var39.hasNext()) {
                  IClass.IMethod var51 = (IClass.IMethod)var39.next();
                  if (var46.getReturnType().isAssignableFrom(var51.getReturnType())) {
                     var46 = var51;
                  }
               }

               var33 = var46;
               var37 = var31.toArray(new IClass[var31.size()]);
               IClass var10003 = var33.getDeclaringIClass();
               Objects.requireNonNull(var10003);
               return new IClass.IMethod(var10003) {
                  {
                     Objects.requireNonNull(var2x);
                  }

                  @Override
                  public IClass.IAnnotation[] getAnnotations() {
                     return var33.getAnnotations();
                  }

                  @Override
                  public Access getAccess() {
                     return var33.getAccess();
                  }

                  @Override
                  public boolean isAbstract() {
                     return true;
                  }

                  @Override
                  public boolean isStatic() {
                     return var33.isStatic();
                  }

                  @Override
                  public IClass getReturnType() throws CompileException {
                     return var33.getReturnType();
                  }

                  @Override
                  public String getName() {
                     return var33.getName();
                  }

                  @Override
                  public IClass[] getParameterTypes2() throws CompileException {
                     return var33.getParameterTypes();
                  }

                  @Override
                  public boolean isVarargs() {
                     return var33.isVarargs();
                  }

                  @Override
                  public IClass[] getThrownExceptions2() {
                     return var37;
                  }
               };
            }

            var33 = (IClass.IMethod)var28.next();
            IClass[] var43 = var33.getParameterTypes();

            for (int var49 = 0; var49 < var43.length; var49++) {
               if (var43[var49] != var37[var49]) {
                  break label222;
               }
            }
         }
      }

      if (!var4) {
         return null;
      }

      StringBuilder var26 = new StringBuilder("Invocation of constructor/method with argument type(s) \"");

      for (int var29 = 0; var29 < var3.length; var29++) {
         if (var29 > 0) {
            var26.append(", ");
         }

         var26.append(Descriptor.toString(var3[var29].getDescriptor()));
      }

      var26.append("\" is ambiguous: ");

      for (int var30 = 0; var30 < var23.size(); var30++) {
         if (var30 > 0) {
            var26.append(" vs. ");
         }

         var26.append("\"" + var23.get(var30) + "\"");
      }

      this.compileError(var26.toString(), var1.getLocation());
      return var2[0];
   }

   private static <T> T assertNonNull(@Nullable T var0) {
      assert var0 != null;
      return (T)var0;
   }

   private boolean isMethodInvocationConvertible(IClass var1, IClass var2, boolean var3) throws CompileException {
      if (var1 == var2) {
         return true;
      }

      if (this.isWideningPrimitiveConvertible(var1, var2)) {
         return true;
      }

      if (this.isWideningReferenceConvertible(var1, var2)) {
         return true;
      }

      if (var3) {
         IClass var4 = this.isBoxingConvertible(var1);
         if (var4 != null) {
            return this.isIdentityConvertible(var4, var2) || this.isWideningReferenceConvertible(var4, var2);
         }
      }

      if (var3) {
         IClass var5 = this.isUnboxingConvertible(var1);
         if (var5 != null) {
            return this.isIdentityConvertible(var5, var2) || this.isWideningPrimitiveConvertible(var5, var2);
         }
      }

      return this.isNullConvertible(var1, var2);
   }

   private void checkThrownExceptions(Java.Invocation var1, IClass.IMethod var2) throws CompileException {
      IClass[] var3 = var2.getThrownExceptions();

      for (IClass var7 : var3) {
         this.checkThrownException(var1, var7, var1.getEnclosingScope());
      }
   }

   private void checkThrownException(Java.Locatable var1, IType var2, Java.Scope var3) throws CompileException {
      if (!(var2 instanceof IClass) || !this.iClassLoader.TYPE_java_lang_Throwable.isAssignableFrom((IClass)var2)) {
         this.compileError("Thrown object of type \"" + var2 + "\" is not assignable to \"Throwable\"", var1.getLocation());
      }

      IClass var4 = (IClass)var2;
      if (!this.iClassLoader.TYPE_java_lang_RuntimeException.isAssignableFrom(var4) && !this.iClassLoader.TYPE_java_lang_Error.isAssignableFrom(var4)) {
         label83:
         while (true) {
            if (var3 instanceof Java.TryStatement) {
               Java.TryStatement var5 = (Java.TryStatement)var3;

               for (int var6 = 0; var6 < var5.catchClauses.size(); var6++) {
                  Java.CatchClause var7 = var5.catchClauses.get(var6);

                  label76:
                  for (Java.Type var11 : var7.catchParameter.types) {
                     IClass var12 = this.getRawType(var11);
                     if (var12.isAssignableFrom(var4)) {
                        var7.reachable = true;
                        return;
                     }

                     if (var4.isAssignableFrom(var12)) {
                        for (int var13 = 0; var13 < var6; var13++) {
                           for (Java.Type var17 : var5.catchClauses.get(var13).catchParameter.types) {
                              if (this.getRawType(var17).isAssignableFrom(var12)) {
                                 continue label76;
                              }
                           }
                        }

                        var7.reachable = true;
                     }
                  }
               }
            } else {
               if (var3 instanceof Java.FunctionDeclarator) {
                  Java.FunctionDeclarator var18 = (Java.FunctionDeclarator)var3;
                  Java.Type[] var19 = var18.thrownExceptions;
                  int var20 = var19.length;
                  int var21 = 0;

                  while (true) {
                     if (var21 >= var20) {
                        break label83;
                     }

                     Java.Type var22 = var19[var21];
                     if (this.getRawType(var22).isAssignableFrom(var4)) {
                        return;
                     }

                     var21++;
                  }
               }

               if (var3 instanceof Java.TypeBodyDeclaration) {
                  break;
               }
            }

            var3 = var3.getEnclosingScope();
         }

         this.compileError(
            "Thrown exception of type \""
               + var2
               + "\" is neither caught by a \"try...catch\" block nor declared in the \"throws\" clause of the declaring function",
            var1.getLocation()
         );
      }
   }

   private IType getTargetIType(Java.QualifiedThisReference var1) throws CompileException {
      return var1.targetIType != null ? var1.targetIType : (var1.targetIType = this.getType(var1.qualification));
   }

   @Nullable
   Java.LocalVariable isIntLv(Java.Crement var1) throws CompileException {
      if (!(var1.operand instanceof Java.AmbiguousName)) {
         return null;
      }

      Java.AmbiguousName var2 = (Java.AmbiguousName)var1.operand;
      Java.Atom var3 = this.reclassify(var2);
      if (!(var3 instanceof Java.LocalVariableAccess)) {
         return null;
      }

      Java.LocalVariableAccess var4 = (Java.LocalVariableAccess)var3;
      Java.LocalVariable var5 = var4.localVariable;
      if (var5.finaL) {
         this.compileError("Must not increment or decrement \"final\" local variable", var4.getLocation());
      }

      return var5.type == IClass.INT ? var5 : null;
   }

   private IClass resolve(final Java.TypeDeclaration var1) {
      final Java.AbstractTypeDeclaration var2 = (Java.AbstractTypeDeclaration)var1;
      return var2.resolvedType != null
         ? var2.resolvedType
         : (
            var2.resolvedType = new IClass() {
               @Nullable
               private IClass[] declaredClasses;

               @Override
               protected ITypeVariable[] getITypeVariables2() throws CompileException {
                  if (!(var2 instanceof Java.NamedTypeDeclaration)) {
                     return new ITypeVariable[0];
                  }

                  Java.NamedTypeDeclaration var1x = (Java.NamedTypeDeclaration)var2;
                  Java.TypeParameter[] var2x = var1x.getOptionalTypeParameters();
                  if (var2x == null) {
                     return new ITypeVariable[0];
                  }

                  ITypeVariable[] var3 = new ITypeVariable[var2x.length];

                  for (int var4 = 0; var4 < var3.length; var4++) {
                     final Java.TypeParameter var5 = var2x[var4];
                     final ITypeVariableOrIClass[] var6 = new ITypeVariableOrIClass[var5.bound == null ? 0 : var5.bound.length];

                     for (int var7 = 0; var7 < var6.length; var7++) {
                        IType var8 = UnitCompiler.this.getType(var5.bound[var7]);
                        assert var8 instanceof ITypeVariableOrIClass;
                        var6[var7] = (ITypeVariableOrIClass)var8;
                     }

                     var3[var4] = new ITypeVariable() {
                        @Override
                        public String getName() {
                           return var5.name;
                        }

                        @Override
                        public ITypeVariableOrIClass[] getBounds() {
                           return var6;
                        }
                     };
                  }

                  return var3;
               }

               @Override
               protected IClass.IMethod[] getDeclaredIMethods2() {
                  ArrayList var1x = new ArrayList(var2.getMethodDeclarations().size());

                  for (Java.MethodDeclarator var3 : var2.getMethodDeclarations()) {
                     var1x.add(UnitCompiler.this.toIMethod(var3));
                  }

                  if (var1 instanceof Java.EnumDeclaration) {
                     var1x.add(new IClass.IMethod() {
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
                           return true;
                        }

                        @Override
                        public boolean isAbstract() {
                           return false;
                        }

                        @Override
                        public String getName() {
                           return "values";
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
                           IClass var1xx = var2.resolvedType;
                           assert var1xx != null;
                           return UnitCompiler.this.iClassLoader.getArrayIClass(var1xx);
                        }
                     });
                     var1x.add(new IClass.IMethod() {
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
                           return true;
                        }

                        @Override
                        public boolean isAbstract() {
                           return false;
                        }

                        @Override
                        public String getName() {
                           return "valueOf";
                        }

                        @Override
                        public IClass[] getParameterTypes2() {
                           return new IClass[]{UnitCompiler.this.iClassLoader.TYPE_java_lang_String};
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
                           IClass var1x = var2.resolvedType;
                           assert var1x != null;
                           return var1x;
                        }
                     });
                  }

                  return var1x.toArray(new IClass.IMethod[var1x.size()]);
               }

               @Override
               protected IClass[] getDeclaredIClasses2() {
                  if (this.declaredClasses != null) {
                     return this.declaredClasses;
                  }

                  Collection var1x = var1.getMemberTypeDeclarations();
                  IClass[] var2x = new IClass[var1x.size()];
                  int var3 = 0;

                  for (Java.MemberTypeDeclaration var5 : var1x) {
                     var2x[var3++] = UnitCompiler.this.resolve(var5);
                  }

                  return this.declaredClasses = var2x;
               }

               @Nullable
               @Override
               protected IClass getDeclaringIClass2() {
                  Java.Scope var1x;
                  for (var1x = var2; !(var1x instanceof Java.TypeBodyDeclaration); var1x = var1x.getEnclosingScope()) {
                     if (var1x instanceof Java.CompilationUnit) {
                        return null;
                     }
                  }

                  return UnitCompiler.this.resolve((Java.AbstractTypeDeclaration)var1x.getEnclosingScope());
               }

               @Nullable
               @Override
               protected IClass getOuterIClass2() {
                  Java.AbstractTypeDeclaration var1x = (Java.AbstractTypeDeclaration)UnitCompiler.getOuterClass(var2);
                  return var1x == null ? null : UnitCompiler.this.resolve(var1x);
               }

               @Override
               protected String getDescriptor2() {
                  return Descriptor.fromClassName(var2.getClassName());
               }

               @Override
               public boolean isArray() {
                  return false;
               }

               @Override
               protected IClass getComponentType2() {
                  throw new InternalCompilerException(var1.getLocation(), "SNO: Non-array type has no component type");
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
               protected IClass.IConstructor[] getDeclaredIConstructors2() {
                  if (!(var2 instanceof Java.AbstractClassDeclaration)) {
                     return new IClass.IConstructor[0];
                  }

                  Java.AbstractClassDeclaration var1x = (Java.AbstractClassDeclaration)var2;
                  Java.ConstructorDeclarator[] var2x = var1x.getConstructors();
                  IClass.IConstructor[] var3 = new IClass.IConstructor[var2x.length];

                  for (int var4 = 0; var4 < var2x.length; var4++) {
                     var3[var4] = UnitCompiler.this.toIConstructor(var2x[var4]);
                  }

                  return var3;
               }

               @Override
               protected IClass.IField[] getDeclaredIFields2() {
                  if (var2 instanceof Java.AbstractClassDeclaration) {
                     Java.AbstractClassDeclaration var6 = (Java.AbstractClassDeclaration)var2;
                     ArrayList var7 = new ArrayList();

                     for (Java.FieldDeclaration var10 : Iterables.filterByClass(var6.fieldDeclarationsAndInitializers, Java.FieldDeclaration.class)) {
                        var7.addAll(Arrays.asList(UnitCompiler.this.compileFields(var10)));
                     }

                     if (var2 instanceof Java.EnumDeclaration) {
                        Java.EnumDeclaration var9 = (Java.EnumDeclaration)var2;

                        for (Java.EnumConstant var5 : var9.getConstants()) {
                           var7.add(
                              UnitCompiler.this.compileField(
                                 var9,
                                 new Java.Annotation[0],
                                 Access.PUBLIC,
                                 true,
                                 true,
                                 new Java.SimpleType(var9.getLocation(), UnitCompiler.this.resolve(var9)),
                                 0,
                                 var5.name,
                                 null
                              )
                           );
                        }
                     }

                     return var7.toArray(new IClass.IField[var7.size()]);
                  } else {
                     if (!(var2 instanceof Java.InterfaceDeclaration)) {
                        throw new InternalCompilerException(
                           var1.getLocation(), "SNO: AbstractTypeDeclaration is neither ClassDeclaration nor InterfaceDeclaration"
                        );
                     }

                     Java.InterfaceDeclaration var1x = (Java.InterfaceDeclaration)var2;
                     ArrayList var2x = new ArrayList();

                     for (Java.FieldDeclaration var4 : Iterables.filterByClass(var1x.constantDeclarations, Java.FieldDeclaration.class)) {
                        var2x.addAll(Arrays.asList(UnitCompiler.this.compileFields(var4)));
                     }

                     return var2x.toArray(new IClass.IField[var2x.size()]);
                  }
               }

               @Override
               public IClass.IField[] getSyntheticIFields() {
                  if (var2 instanceof Java.AbstractClassDeclaration) {
                     Collection var1x = ((Java.AbstractClassDeclaration)var2).syntheticFields.values();
                     return var1x.toArray(new IClass.IField[var1x.size()]);
                  } else {
                     return new IClass.IField[0];
                  }
               }

               @Nullable
               @Override
               protected IClass getSuperclass2() throws CompileException {
                  if (var2 instanceof Java.EnumDeclaration) {
                     return UnitCompiler.this.iClassLoader.TYPE_java_lang_Enum;
                  }

                  if (var2 instanceof Java.AnonymousClassDeclaration) {
                     IClass var4 = UnitCompiler.this.getRawType(((Java.AnonymousClassDeclaration)var2).baseType);
                     return UnitCompiler.isInterface(var4) ? UnitCompiler.this.iClassLoader.TYPE_java_lang_Object : var4;
                  }

                  if (var2 instanceof Java.NamedClassDeclaration) {
                     Java.NamedClassDeclaration var1x = (Java.NamedClassDeclaration)var2;
                     Java.Type var2x = var1x.extendedType;
                     if (var2x == null) {
                        return UnitCompiler.this.iClassLoader.TYPE_java_lang_Object;
                     }

                     IClass var3 = UnitCompiler.this.getRawType(var2x);
                     if (var3.isInterface()) {
                        UnitCompiler.this.compileError("\"" + var3.toString() + "\" is an interface; classes can only extend a class", var1.getLocation());
                     }

                     return var3;
                  } else {
                     return null;
                  }
               }

               @Override
               public Access getAccess() {
                  if (var2 instanceof Java.MemberClassDeclaration) {
                     return ((Java.MemberClassDeclaration)var2).getAccess();
                  } else if (var2 instanceof Java.PackageMemberClassDeclaration) {
                     return ((Java.PackageMemberClassDeclaration)var2).getAccess();
                  } else if (var2 instanceof Java.MemberInterfaceDeclaration) {
                     return ((Java.MemberInterfaceDeclaration)var2).getAccess();
                  } else if (var2 instanceof Java.PackageMemberInterfaceDeclaration) {
                     return ((Java.PackageMemberInterfaceDeclaration)var2).getAccess();
                  } else if (var2 instanceof Java.AnonymousClassDeclaration) {
                     return Access.PUBLIC;
                  } else if (var2 instanceof Java.LocalClassDeclaration) {
                     return Access.PUBLIC;
                  } else {
                     throw new InternalCompilerException(var1.getLocation(), var2.getClass().getName());
                  }
               }

               @Override
               public boolean isFinal() {
                  return var2 instanceof Java.NamedClassDeclaration && ((Java.NamedClassDeclaration)var2).isFinal();
               }

               @Override
               protected IClass[] getInterfaces2() throws CompileException {
                  if (var2 instanceof Java.AnonymousClassDeclaration) {
                     IClass var5 = UnitCompiler.this.getRawType(((Java.AnonymousClassDeclaration)var2).baseType);
                     return var5.isInterface() ? new IClass[]{var5} : new IClass[0];
                  }

                  if (var2 instanceof Java.NamedClassDeclaration) {
                     Java.NamedClassDeclaration var4 = (Java.NamedClassDeclaration)var2;
                     IClass[] var6 = new IClass[var4.implementedTypes.length];

                     for (int var7 = 0; var7 < var6.length; var7++) {
                        var6[var7] = UnitCompiler.this.getRawType(var4.implementedTypes[var7]);
                        if (!var6[var7].isInterface()) {
                           UnitCompiler.this.compileError(
                              "\"" + var6[var7].toString() + "\" is not an interface; classes can only implement interfaces", var1.getLocation()
                           );
                        }
                     }

                     return var6;
                  } else if (var2 instanceof Java.InterfaceDeclaration) {
                     Java.InterfaceDeclaration var1x = (Java.InterfaceDeclaration)var2;
                     IClass[] var2x = new IClass[var1x.extendedTypes.length];

                     for (int var3 = 0; var3 < var2x.length; var3++) {
                        var2x[var3] = UnitCompiler.this.getRawType(var1x.extendedTypes[var3]);
                        if (!var2x[var3].isInterface()) {
                           UnitCompiler.this.compileError(
                              "\"" + var2x[var3].toString() + "\" is not an interface; interfaces can only extend interfaces", var1.getLocation()
                           );
                        }
                     }

                     return var2x;
                  } else {
                     throw new InternalCompilerException(
                        var1.getLocation(), "SNO: AbstractTypeDeclaration is neither ClassDeclaration nor InterfaceDeclaration"
                     );
                  }
               }

               @Override
               protected IClass.IAnnotation[] getIAnnotations2() throws CompileException {
                  return UnitCompiler.this.toIAnnotations(var1.getAnnotations());
               }

               @Override
               public boolean isAbstract() {
                  return var2 instanceof Java.InterfaceDeclaration
                     || var2 instanceof Java.NamedClassDeclaration && ((Java.NamedClassDeclaration)var2).isAbstract();
               }

               @Override
               public boolean isEnum() {
                  return var2 instanceof Java.EnumDeclaration;
               }

               @Override
               public boolean isInterface() {
                  return var2 instanceof Java.InterfaceDeclaration;
               }
            }
         );
   }

   private void referenceThis(Java.Locatable var1, Java.AbstractTypeDeclaration var2, Java.TypeBodyDeclaration var3, IType var4) throws CompileException {
      List var5 = getOuterClasses(var2);
      if (isStaticContext(var3)) {
         this.compileError("No current instance available in static context", var1.getLocation());
      }

      int var6 = 0;

      while (true) {
         if (var6 >= var5.size()) {
            this.compileError("\"" + var2 + "\" is not enclosed by \"" + var4 + "\"", var1.getLocation());
            break;
         }

         if (isAssignableFrom(var4, this.resolve((Java.TypeDeclaration)var5.get(var6)))) {
            break;
         }

         var6++;
      }

      int var7;
      if (var3 instanceof Java.ConstructorDeclarator) {
         if (var6 == 0) {
            this.load(var1, this.resolve(var2), 0);
            return;
         }

         Java.ConstructorDeclarator var8 = (Java.ConstructorDeclarator)var3;
         String var9 = "this$" + (var5.size() - 2);
         Java.LocalVariable var10 = var8.syntheticParameters.get(var9);
         if (var10 == null) {
            throw new InternalCompilerException(var1.getLocation(), "SNO: Synthetic parameter \"" + var9 + "\" not found");
         }

         this.load(var1, var10);
         var7 = 1;
      } else {
         this.load(var1, this.resolve(var2), 0);
         var7 = 0;
      }

      while (var7 < var6) {
         Java.InnerClassDeclaration var11 = (Java.InnerClassDeclaration)var5.get(var7);
         Java.TypeDeclaration var12 = (Java.TypeDeclaration)var5.get(var7 + 1);
         UnitCompiler.SimpleIField var13 = new UnitCompiler.SimpleIField(this.resolve(var11), "this$" + (var5.size() - var7 - 2), this.resolve(var12));
         var11.defineSyntheticField(var13);
         this.getfield(var1, var13);
         var7++;
      }
   }

   private static List<Java.TypeDeclaration> getOuterClasses(Java.TypeDeclaration var0) {
      ArrayList var1 = new ArrayList();

      for (Java.TypeDeclaration var2 = var0; var2 != null; var2 = getOuterClass(var2)) {
         var1.add(var2);
      }

      return var1;
   }

   @Nullable
   static Java.TypeDeclaration getOuterClass(Java.TypeDeclaration var0) {
      if (var0 instanceof Java.PackageMemberClassDeclaration) {
         return null;
      }

      if (var0 instanceof Java.MemberEnumDeclaration) {
         return null;
      }

      if (!(var0 instanceof Java.LocalClassDeclaration)) {
         if (var0 instanceof Java.MemberClassDeclaration && ((Java.MemberClassDeclaration)var0).isStatic()) {
            return null;
         }

         Java.Scope var3;
         for (var3 = var0; !(var3 instanceof Java.TypeBodyDeclaration); var3 = var3.getEnclosingScope()) {
            if (var3 instanceof Java.ConstructorInvocation) {
               return null;
            }

            if (var3 instanceof Java.CompilationUnit) {
               return null;
            }
         }

         return isStaticContext((Java.TypeBodyDeclaration)var3) ? null : (Java.AbstractTypeDeclaration)var3.getEnclosingScope();
      } else {
         Java.Scope var1 = var0.getEnclosingScope();

         while (!(var1 instanceof Java.FunctionDeclarator) && !(var1 instanceof Java.Initializer)) {
            var1 = var1.getEnclosingScope();
         }

         if (var1 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var1).isStatic()) {
            return null;
         }

         if (var1 instanceof Java.Initializer && ((Java.Initializer)var1).isStatic()) {
            return null;
         }

         while (!(var1 instanceof Java.TypeDeclaration)) {
            var1 = var1.getEnclosingScope();
         }

         Java.TypeDeclaration var2 = (Java.TypeDeclaration)var1;
         return var2 instanceof Java.AbstractClassDeclaration ? var2 : null;
      }
   }

   private IClass getIClass(Java.ThisReference var1) throws CompileException {
      if (var1.iClass != null) {
         return var1.iClass;
      }

      Java.Scope var2 = var1.getEnclosingScope();

      while (var2 instanceof Java.Statement || var2 instanceof Java.CatchClause) {
         var2 = var2.getEnclosingScope();
      }

      if (var2 instanceof Java.FunctionDeclarator) {
         Java.FunctionDeclarator var3 = (Java.FunctionDeclarator)var2;
         if (var3 instanceof Java.MethodDeclarator && ((Java.MethodDeclarator)var3).isStatic()) {
            this.compileError("No current instance available in static method", var1.getLocation());
         }
      }

      while (!(var2 instanceof Java.TypeDeclaration)) {
         var2 = var2.getEnclosingScope();
      }

      if (!(var2 instanceof Java.AbstractClassDeclaration)) {
         this.compileError("Only methods of classes can have a current instance", var1.getLocation());
      }

      return var1.iClass = this.resolve((Java.AbstractClassDeclaration)var2);
   }

   private IType getReturnType(Java.FunctionDeclarator var1) throws CompileException {
      return var1.returnType != null ? var1.returnType : (var1.returnType = this.getType(var1.type));
   }

   IClass.IConstructor toIConstructor(final Java.ConstructorDeclarator var1) {
      if (var1.iConstructor != null) {
         return var1.iConstructor;
      }

      IClass var10004 = this.resolve(var1.getDeclaringType());
      Objects.requireNonNull(var10004);
      var1.iConstructor = new IClass.IConstructor(var10004) {
         @Nullable
         private IClass.IAnnotation[] ias;

         {
            Objects.requireNonNull(var2);
         }

         @Override
         public Access getAccess() {
            return var1.getAccess();
         }

         @Override
         public IClass.IAnnotation[] getAnnotations() {
            if (this.ias != null) {
               return this.ias;
            }

            try {
               return this.ias = UnitCompiler.this.toIAnnotations(var1.getAnnotations());
            } catch (CompileException var2) {
               throw new InternalCompilerException(var1.getLocation(), null, var2);
            }
         }

         @Override
         public MethodDescriptor getDescriptor2() throws CompileException {
            if (!(var1.getDeclaringClass() instanceof Java.InnerClassDeclaration)) {
               return super.getDescriptor2();
            }

            if (var1.getDeclaringClass() instanceof Java.MemberEnumDeclaration) {
               return super.getDescriptor2();
            }

            ArrayList var1x = new ArrayList();
            IClass var2 = UnitCompiler.this.resolve(var1.getDeclaringClass()).getOuterIClass();
            if (var2 != null) {
               var1x.add(var2.getDescriptor());
            }

            for (IClass.IField var4 : var1.getDeclaringClass().syntheticFields.values()) {
               if (var4.getName().startsWith("val$")) {
                  var1x.add(var4.getType().getDescriptor());
               }
            }

            for (IClass var6 : this.getParameterTypes2()) {
               var1x.add(var6.getDescriptor());
            }

            return new MethodDescriptor("V", var1x.toArray(new String[var1x.size()]));
         }

         @Override
         public boolean isVarargs() {
            return var1.formalParameters.variableArity;
         }

         @Override
         public IClass[] getParameterTypes2() throws CompileException {
            Java.FunctionDeclarator.FormalParameter[] var1x = var1.formalParameters.parameters;
            IClass[] var2 = new IClass[var1x.length];

            for (int var3 = 0; var3 < var1x.length; var3++) {
               IClass var4 = UnitCompiler.this.getRawType(var1x[var3].type);
               if (var3 == var1x.length - 1 && var1.formalParameters.variableArity) {
                  var4 = UnitCompiler.this.iClassLoader.getArrayIClass(UnitCompiler.rawTypeOf(var4));
               }

               var2[var3] = var4;
            }

            return var2;
         }

         @Override
         public IClass[] getThrownExceptions2() throws CompileException {
            IClass[] var1x = new IClass[var1.thrownExceptions.length];

            for (int var2 = 0; var2 < var1x.length; var2++) {
               var1x[var2] = UnitCompiler.this.getRawType(var1.thrownExceptions[var2]);
            }

            return var1x;
         }

         @Override
         public String toString() {
            StringBuilder var1x = new StringBuilder().append(var1.getDeclaringType().getClassName()).append('(');
            Java.FunctionDeclarator.FormalParameter[] var2 = var1.formalParameters.parameters;

            for (int var3 = 0; var3 < var2.length; var3++) {
               if (var3 != 0) {
                  var1x.append(", ");
               }

               var1x.append(var2[var3].toString(var3 == var2.length - 1 && var1.formalParameters.variableArity));
            }

            return var1x.append(')').toString();
         }
      };
      return var1.iConstructor;
   }

   public IClass.IMethod toIMethod(final Java.MethodDeclarator var1) {
      if (var1.iMethod != null) {
         return var1.iMethod;
      }

      IClass var10004 = this.resolve(var1.getDeclaringType());
      Objects.requireNonNull(var10004);
      var1.iMethod = new IClass.IMethod(var10004) {
         @Nullable
         IClass.IAnnotation[] ias;

         {
            Objects.requireNonNull(var2);
         }

         @Override
         public Access getAccess() {
            return var1.getDeclaringType() instanceof Java.InterfaceDeclaration && var1.getAccess() == Access.DEFAULT ? Access.PUBLIC : var1.getAccess();
         }

         @Override
         public IClass.IAnnotation[] getAnnotations() {
            if (this.ias != null) {
               return this.ias;
            }

            try {
               return this.ias = UnitCompiler.this.toIAnnotations(var1.getAnnotations());
            } catch (CompileException var2) {
               throw new InternalCompilerException(var1.getLocation(), null, var2);
            }
         }

         @Override
         public boolean isVarargs() {
            return var1.formalParameters.variableArity;
         }

         @Override
         public IClass[] getParameterTypes2() throws CompileException {
            Java.FunctionDeclarator.FormalParameter[] var1x = var1.formalParameters.parameters;
            IClass[] var2 = new IClass[var1x.length];

            for (int var3 = 0; var3 < var1x.length; var3++) {
               IClass var4 = UnitCompiler.this.getRawType(var1x[var3].type);
               if (var3 == var1x.length - 1 && var1.formalParameters.variableArity) {
                  var4 = UnitCompiler.this.iClassLoader.getArrayIClass(var4);
               }

               var2[var3] = var4;
            }

            return var2;
         }

         @Override
         public IClass[] getThrownExceptions2() throws CompileException {
            ArrayList var1x = new ArrayList();

            for (Java.Type var5 : var1.thrownExceptions) {
               if (var5 instanceof Java.ReferenceType) {
                  String[] var6 = ((Java.ReferenceType)var5).identifiers;
                  if (var6.length == 1 && UnitCompiler.LOOKS_LIKE_TYPE_PARAMETER.matcher(var6[0]).matches()) {
                     continue;
                  }
               }

               var1x.add(UnitCompiler.this.getRawType(var5));
            }

            return var1x.toArray(new IClass[var1x.size()]);
         }

         @Override
         public boolean isStatic() {
            return var1.isStatic();
         }

         @Override
         public boolean isAbstract() {
            return var1.getDeclaringType() instanceof Java.InterfaceDeclaration && !var1.isDefault() && var1.getAccess() != Access.PRIVATE || var1.isAbstract();
         }

         @Override
         public IClass getReturnType() throws CompileException {
            return UnitCompiler.rawTypeOf(UnitCompiler.this.getReturnType(var1));
         }

         @Override
         public String getName() {
            return var1.name;
         }
      };
      return var1.iMethod;
   }

   private IClass.IInvocable toIInvocable(final Java.FunctionDeclarator var1) {
      IClass.IInvocable var2 = var1.accept(new Visitor.FunctionDeclaratorVisitor<IClass.IInvocable, RuntimeException>() {
         public IClass.IInvocable visitMethodDeclarator(Java.MethodDeclarator var1x) {
            return UnitCompiler.this.toIMethod((Java.MethodDeclarator)var1);
         }

         public IClass.IInvocable visitConstructorDeclarator(Java.ConstructorDeclarator var1x) {
            return UnitCompiler.this.toIConstructor((Java.ConstructorDeclarator)var1);
         }
      });
      assert var2 != null;
      return var2;
   }

   @Nullable
   private IClass importSingleType(String var1, Location var2) throws CompileException {
      String[] var3 = this.getSingleTypeImport(var1, var2);
      if (var3 == null) {
         return null;
      } else {
         IClass var4 = this.findTypeByFullyQualifiedName(var2, var3);
         if (var4 == null) {
            this.compileError("Imported class \"" + Java.join(var3, ".") + "\" could not be loaded", var2);
            return this.iClassLoader.TYPE_java_lang_Object;
         } else {
            return var4;
         }
      }
   }

   @Nullable
   public String[] getSingleTypeImport(String var1, Location var2) throws CompileException {
      Map var3 = this.singleTypeImports;
      if (var3 == null) {
         final ArrayList var4 = new ArrayList();

         for (Java.AbstractCompilationUnit.ImportDeclaration var8 : this.abstractCompilationUnit.importDeclarations) {
            var8.accept(new Visitor.ImportVisitor<Void, RuntimeException>() {
               @Nullable
               public Void visitSingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) {
                  var4.add(var1);
                  return null;
               }

               @Nullable
               public Void visitTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) {
                  return null;
               }

               @Nullable
               public Void visitSingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) {
                  return null;
               }

               @Nullable
               public Void visitStaticImportOnDemandDeclaration(Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1) {
                  return null;
               }
            });
         }

         var3 = new HashMap();

         for (Java.AbstractCompilationUnit.SingleTypeImportDeclaration var11 : var4) {
            String[] var12 = var11.identifiers;
            String var13 = last(var12);
            String[] var9 = var3.put(var13, var12);
            if (var9 != null && !Arrays.equals(var9, var12)) {
               this.compileError(
                  "Class \"" + var13 + "\" was previously imported as \"" + Java.join(var9, ".") + "\", now as \"" + Java.join(var12, ".") + "\"",
                  var11.getLocation()
               );
            }

            if (this.findTypeByFullyQualifiedName(var2, var12) == null) {
               this.compileError("A class \"" + Java.join(var12, ".") + "\" could not be found", var11.getLocation());
            }
         }

         this.singleTypeImports = var3;
      }

      return (String[])var3.get(var1);
   }

   @Nullable
   public IClass importTypeOnDemand(String var1, Location var2) throws CompileException {
      IClass var3 = this.onDemandImportableTypes.get(var1);
      if (var3 == null) {
         var3 = this.importTypeOnDemand2(var1, var2);
         this.onDemandImportableTypes.put(var1, var3);
      }

      return var3;
   }

   @Nullable
   private IClass importTypeOnDemand2(String var1, Location var2) throws CompileException {
      IClass var3 = null;

      for (Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var5 : this.getTypeImportOnDemandImportDeclarations()) {
         IClass var6 = this.findTypeByFullyQualifiedName(var2, concat(var5.identifiers, var1));
         if (var6 != null) {
            if (var3 != null && var3 != var6) {
               this.compileError("Ambiguous class name: \"" + var3 + "\" vs. \"" + var6 + "\"", var2);
            }

            var3 = var6;
         }
      }

      return var3 == null ? null : var3;
   }

   private Collection<Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration> getTypeImportOnDemandImportDeclarations() {
      ArrayList var1 = new ArrayList();

      for (Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var3 : Iterables.filterByClass(
         this.abstractCompilationUnit.importDeclarations, Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration.class
      )) {
         var1.add(var3);
      }

      var1.add(new Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration(Location.NOWHERE, new String[]{"java", "lang"}));
      return var1;
   }

   private IClass consT(Java.Locatable var1, @Nullable Object var2) throws CompileException {
      if (var2 instanceof Character) {
         this.consT(var1, ((Character)var2).charValue());
         return IClass.INT;
      }

      if (var2 instanceof Byte || var2 instanceof Short || var2 instanceof Integer) {
         this.consT(var1, ((Number)var2).intValue());
         return IClass.INT;
      }

      if (Boolean.TRUE.equals(var2)) {
         this.consT(var1, 1);
         return IClass.BOOLEAN;
      }

      if (Boolean.FALSE.equals(var2)) {
         this.consT(var1, 0);
         return IClass.BOOLEAN;
      }

      if (var2 instanceof Float) {
         this.consT(var1, ((Float)var2).floatValue());
         return IClass.FLOAT;
      }

      if (var2 instanceof Long) {
         this.consT(var1, ((Long)var2).longValue());
         return IClass.LONG;
      }

      if (var2 instanceof Double) {
         this.consT(var1, ((Double)var2).doubleValue());
         return IClass.DOUBLE;
      }

      if (var2 instanceof String) {
         String var3 = (String)var2;
         String[] var4 = makeUtf8Able(var3);
         this.consT(var1, var4[0]);

         for (int var5 = 1; var5 < var4.length; var5++) {
            this.consT(var1, var4[var5]);
            this.invokeMethod(var1, this.iClassLoader.METH_java_lang_String__concat__java_lang_String);
         }

         return this.iClassLoader.TYPE_java_lang_String;
      } else if (var2 instanceof IClass) {
         this.consT(var1, (IClass)var2);
         return this.iClassLoader.TYPE_java_lang_Class;
      } else if (var2 == null) {
         this.aconstnull(var1);
         return IClass.NULL;
      } else {
         throw new InternalCompilerException(var1.getLocation(), "Unknown literal \"" + var2 + "\"");
      }
   }

   private static String[] makeUtf8Able(String var0) {
      if (var0.length() < 21845) {
         return new String[]{var0};
      }

      int var1 = var0.length();
      int var2 = 0;
      int var3 = 0;
      ArrayList var4 = new ArrayList();
      int var5 = 0;

      while (true) {
         if (var5 == var1) {
            var4.add(var0.substring(var3));
            break;
         }

         if (var2 >= 65532) {
            var4.add(var0.substring(var3, var5));
            if (var5 + 21845 > var1) {
               var4.add(var0.substring(var5));
               break;
            }

            var3 = var5;
            var2 = 0;
         }

         char var6 = var0.charAt(var5);
         if (var6 >= 1 && var6 <= 127) {
            var2++;
         } else if (var6 > 2047) {
            var2 += 3;
         } else {
            var2 += 2;
         }

         var5++;
      }

      return var4.toArray(new String[var4.size()]);
   }

   private void consT(Java.Locatable var1, IClass var2, int var3) {
      if (var2 == IClass.BYTE || var2 == IClass.CHAR || var2 == IClass.INT || var2 == IClass.SHORT || var2 == IClass.BOOLEAN) {
         this.consT(var1, var3);
      } else if (var2 == IClass.LONG) {
         this.consT(var1, (long)var3);
      } else if (var2 == IClass.FLOAT) {
         this.consT(var1, (float)var3);
      } else {
         if (var2 != IClass.DOUBLE) {
            throw new AssertionError(var2);
         }

         this.consT(var1, (double)var3);
      }
   }

   private void consT(Java.Locatable var1, int var2) {
      this.addLineNumberOffset(var1);
      if (var2 >= -1 && var2 <= 5) {
         this.write(3 + var2);
      } else if (var2 >= -128 && var2 <= 127) {
         this.write(16);
         this.writeByte(var2);
      } else if (var2 >= -32768 && var2 <= 32767) {
         this.write(17);
         this.writeShort(var2);
      } else {
         this.writeLdc(this.addConstantIntegerInfo(var2));
      }

      this.getCodeContext().pushIntOperand();
   }

   private void consT(Java.Locatable var1, long var2) {
      this.addLineNumberOffset(var1);
      if (var2 != 0L && var2 != 1L) {
         this.writeLdc2(this.addConstantLongInfo(var2));
      } else {
         this.write(9 + (int)var2);
      }

      this.getCodeContext().pushLongOperand();
   }

   private void consT(Java.Locatable var1, float var2) {
      this.addLineNumberOffset(var1);
      if (Float.floatToIntBits(var2) != Float.floatToIntBits(0.0F) && var2 != 1.0F && var2 != 2.0F) {
         this.writeLdc(this.addConstantFloatInfo(var2));
      } else {
         this.write(11 + (int)var2);
      }

      this.getCodeContext().pushFloatOperand();
   }

   private void consT(Java.Locatable var1, double var2) {
      this.addLineNumberOffset(var1);
      if (Double.doubleToLongBits(var2) != Double.doubleToLongBits(0.0) && var2 != 1.0) {
         this.writeLdc2(this.addConstantDoubleInfo(var2));
      } else {
         this.write(14 + (int)var2);
      }

      this.getCodeContext().pushDoubleOperand();
   }

   private void consT(Java.Locatable var1, String var2) {
      this.addLineNumberOffset(var1);
      this.writeLdc(this.addConstantStringInfo(var2));
      this.getCodeContext().pushObjectOperand("Ljava/lang/String;");
   }

   private void consT(Java.Locatable var1, IClass var2) {
      this.addLineNumberOffset(var1);
      this.writeLdc(this.addConstantClassInfo(var2));
      this.getCodeContext().pushObjectOperand("Ljava/lang/Class;");
   }

   private void castConversion(Java.Locatable var1, IType var2, IType var3, @Nullable Object var4) throws CompileException {
      if (!this.tryCastConversion(var1, var2, var3, var4)) {
         this.compileError("Cast conversion not possible from type \"" + var2 + "\" to type \"" + var3 + "\"", var1.getLocation());
      }
   }

   private boolean tryCastConversion(Java.Locatable var1, IType var2, IType var3, @Nullable Object var4) throws CompileException {
      return this.tryAssignmentConversion(var1, var2, var3, var4)
         || this.tryNarrowingPrimitiveConversion(var1, var2, var3)
         || this.tryNarrowingReferenceConversion(var1, var2, var3);
   }

   private void assignmentConversion(Java.Locatable var1, IType var2, IType var3, @Nullable Object var4) throws CompileException {
      if (!this.tryAssignmentConversion(var1, var2, var3, var4)) {
         this.compileError("Assignment conversion not possible from type \"" + var2 + "\" to type \"" + var3 + "\"", var1.getLocation());
      }
   }

   private boolean tryAssignmentConversion(Java.Locatable var1, IType var2, IType var3, @Nullable Object var4) throws CompileException {
      LOGGER.entering(null, "tryAssignmentConversion", new Object[]{var1, var2, var3, var4});
      if (this.tryIdentityConversion(var2, var3)) {
         return true;
      }

      if (this.tryWideningPrimitiveConversion(var1, var2, var3)) {
         return true;
      }

      if (this.isWideningReferenceConvertible(var2, var3)) {
         this.getCodeContext().popOperand(var2 == IClass.NULL ? "V" : rawTypeOf(var2).getDescriptor());
         this.getCodeContext().pushOperand(rawTypeOf(var3).getDescriptor());
         return true;
      }

      IClass var5 = this.isBoxingConvertible(var2);
      if (var5 != null) {
         if (this.tryIdentityConversion(var5, var3)) {
            this.boxingConversion(var1, var2, var5);
            return true;
         }

         if (this.isWideningReferenceConvertible(var5, var3)) {
            this.boxingConversion(var1, var2, var5);
            this.getCodeContext().popOperand(var5.getDescriptor());
            this.getCodeContext().pushOperand(rawTypeOf(var3).getDescriptor());
            return true;
         }
      }

      var5 = this.isUnboxingConvertible(var2);
      if (var5 != null) {
         if (this.tryIdentityConversion(var5, var3)) {
            this.unboxingConversion(var1, var2, var5);
            return true;
         }

         if (this.isWideningPrimitiveConvertible(var5, var3)) {
            this.unboxingConversion(var1, var2, var5);
            this.tryWideningPrimitiveConversion(var1, var5, var3);
            return true;
         }
      }

      return var4 != NOT_CONSTANT && this.tryConstantAssignmentConversion(var1, var4, var3) ? true : this.tryNullConversion(var2, var3);
   }

   @Nullable
   private Object constantAssignmentConversion(Java.Locatable var1, @Nullable Object var2, IType var3) throws CompileException {
      if (var2 == NOT_CONSTANT) {
         return NOT_CONSTANT;
      }

      if (var3 == IClass.BOOLEAN) {
         if (var2 instanceof Boolean) {
            return var2;
         }
      } else if (var3 == this.iClassLoader.TYPE_java_lang_String) {
         if (var2 instanceof String || var2 == null) {
            return var2;
         }
      } else if (var3 == IClass.BYTE) {
         if (var2 instanceof Byte) {
            return var2;
         }

         if (!(var2 instanceof Short) && !(var2 instanceof Integer)) {
            if (var2 instanceof Character) {
               char var5 = (Character)var2;
               if (var5 >= -128 && var5 <= 127) {
                  return (byte)var5;
               }
            }
         } else {
            assert var2 != null;
            int var4 = ((Number)var2).intValue();
            if (var4 >= -128 && var4 <= 127) {
               return (byte)var4;
            }
         }
      } else if (var3 == IClass.SHORT) {
         if (var2 instanceof Byte) {
            return ((Number)var2).shortValue();
         }

         if (var2 instanceof Short) {
            return var2;
         }

         if (var2 instanceof Character) {
            char var6 = (Character)var2;
            if (var6 >= -32768 && var6 <= 32767) {
               return (short)var6;
            }
         } else if (var2 instanceof Integer) {
            int var7 = (Integer)var2;
            if (var7 >= -32768 && var7 <= 32767) {
               return (short)var7;
            }
         }
      } else if (var3 == IClass.CHAR) {
         if (var2 instanceof Short) {
            return var2;
         }

         if (var2 instanceof Byte || var2 instanceof Short || var2 instanceof Integer) {
            assert var2 != null;
            int var8 = ((Number)var2).intValue();
            if (var8 >= 0 && var8 <= 65535) {
               return (char)var8;
            }
         }
      } else if (var3 == IClass.INT) {
         if (var2 instanceof Integer) {
            return var2;
         }

         if (var2 instanceof Byte || var2 instanceof Short) {
            assert var2 != null;
            return ((Number)var2).intValue();
         }

         if (var2 instanceof Character) {
            return Integer.valueOf((Character)var2);
         }
      } else if (var3 == IClass.LONG) {
         if (var2 instanceof Long) {
            return var2;
         }

         if (var2 instanceof Byte || var2 instanceof Short || var2 instanceof Integer) {
            assert var2 != null;
            return ((Number)var2).longValue();
         }

         if (var2 instanceof Character) {
            return (long)((Character)var2).charValue();
         }
      } else if (var3 == IClass.FLOAT) {
         if (var2 instanceof Float) {
            return var2;
         }

         if (var2 instanceof Byte || var2 instanceof Short || var2 instanceof Integer || var2 instanceof Long) {
            assert var2 != null;
            return ((Number)var2).floatValue();
         }

         if (var2 instanceof Character) {
            return (float)((Character)var2).charValue();
         }
      } else if (var3 == IClass.DOUBLE) {
         if (var2 instanceof Double) {
            return var2;
         }

         if (var2 instanceof Byte || var2 instanceof Short || var2 instanceof Integer || var2 instanceof Long || var2 instanceof Float) {
            assert var2 != null;
            return ((Number)var2).doubleValue();
         }

         if (var2 instanceof Character) {
            return (double)((Character)var2).charValue();
         }
      } else {
         if (var2 == null && !isPrimitive(var3)) {
            return null;
         }

         if (var2 instanceof String && isAssignableFrom(var3, this.iClassLoader.TYPE_java_lang_String)) {
            return var2;
         }
      }

      if (var2 == null) {
         this.compileError("Cannot convert 'null' to type \"" + var3.toString() + "\"", var1.getLocation());
      } else {
         this.compileError("Cannot convert constant of type \"" + var2.getClass().getName() + "\" to type \"" + var3.toString() + "\"", var1.getLocation());
      }

      return var2;
   }

   private IClass unaryNumericPromotion(Java.Locatable var1, IType var2) throws CompileException {
      var2 = this.convertToPrimitiveNumericType(var1, var2);
      IClass var3 = this.unaryNumericPromotionType(var1, var2);
      this.numericPromotion(var1, var2, var3);
      return var3;
   }

   private void reverseUnaryNumericPromotion(Java.Locatable var1, IClass var2, IType var3) {
      IClass var4 = this.isUnboxingConvertible(var3);
      IType var5 = var4 != null ? var4 : var3;
      if (!this.tryIdentityConversion(var2, var5) && !this.tryNarrowingPrimitiveConversion(var1, var2, var5)) {
         throw new InternalCompilerException(var1.getLocation(), "SNO: reverse unary numeric promotion failed");
      }

      if (var4 != null) {
         this.boxingConversion(var1, var4, var3);
      }
   }

   private IClass convertToPrimitiveNumericType(Java.Locatable var1, IType var2) throws CompileException {
      if (var2 instanceof IClass && ((IClass)var2).isPrimitiveNumeric()) {
         return (IClass)var2;
      } else {
         IClass var3 = this.isUnboxingConvertible(var2);
         if (var3 != null) {
            this.unboxingConversion(var1, var2, var3);
            return var3;
         } else {
            this.compileError("Object of type \"" + var2.toString() + "\" cannot be converted to a numeric type", var1.getLocation());
            return IClass.INT;
         }
      }
   }

   private void numericPromotion(Java.Locatable var1, IType var2, IClass var3) {
      if (!this.tryIdentityConversion(var2, var3) && !this.tryWideningPrimitiveConversion(var1, var2, var3)) {
         throw new InternalCompilerException(var1.getLocation(), "SNO: Conversion failed");
      }
   }

   private IClass unaryNumericPromotionType(Java.Locatable var1, IType var2) throws CompileException {
      if (!(var2 instanceof IClass) || !((IClass)var2).isPrimitiveNumeric()) {
         this.compileError("Unary numeric promotion not possible on non-numeric-primitive type \"" + var2 + "\"", var1.getLocation());
      }

      return var2 == IClass.DOUBLE ? IClass.DOUBLE : (var2 == IClass.FLOAT ? IClass.FLOAT : (var2 == IClass.LONG ? IClass.LONG : IClass.INT));
   }

   private IClass binaryNumericPromotionType(Java.Locatable var1, IType var2, IType var3) throws CompileException {
      if (!(var2 instanceof IClass) || !((IClass)var2).isPrimitiveNumeric() || !(var3 instanceof IClass) || !((IClass)var3).isPrimitiveNumeric()) {
         this.compileError("Binary numeric promotion not possible on types \"" + var2 + "\" and \"" + var3 + "\"", var1.getLocation());
      }

      return var2 == IClass.DOUBLE || var3 == IClass.DOUBLE
         ? IClass.DOUBLE
         : (var2 != IClass.FLOAT && var3 != IClass.FLOAT ? (var2 != IClass.LONG && var3 != IClass.LONG ? IClass.INT : IClass.LONG) : IClass.FLOAT);
   }

   private boolean isIdentityConvertible(IType var1, IType var2) {
      return var1 == var2;
   }

   private boolean tryIdentityConversion(IType var1, IType var2) {
      return var1 == var2;
   }

   private boolean isWideningPrimitiveConvertible(IClass var1, IType var2) {
      return PRIMITIVE_WIDENING_CONVERSIONS.get(var1.getDescriptor() + rawTypeOf(var2).getDescriptor()) != null;
   }

   private boolean tryWideningPrimitiveConversion(Java.Locatable var1, IType var2, IType var3) {
      if (var2 instanceof IParameterizedType) {
         return false;
      }

      if (var3 instanceof IParameterizedType) {
         return false;
      }

      IClass var4 = (IClass)var3;
      int[] var5 = PRIMITIVE_WIDENING_CONVERSIONS.get(rawTypeOf(var2).getDescriptor() + var4.getDescriptor());
      if (var5 == null) {
         return false;
      }

      this.addLineNumberOffset(var1);

      for (int var9 : var5) {
         this.write(var9);
      }

      this.getCodeContext().popOperand();
      this.getCodeContext().pushOperand(var4.getDescriptor());
      return true;
   }

   private static void fillConversionMap(Object[] var0, Map<String, int[]> var1) {
      int[] var2 = null;

      for (Object var6 : var0) {
         if (var6 instanceof int[]) {
            var2 = (int[])var6;
         } else {
            var1.put((String)var6, var2);
         }
      }
   }

   private boolean isWideningReferenceConvertible(IType var1, IType var2) throws CompileException {
      IClass var3 = rawTypeOf(var1);
      IClass var4 = rawTypeOf(var2);
      if (var4.isPrimitive() || var1 == var2) {
         return false;
      } else {
         return var3 == IClass.NULL ? false : var4.isAssignableFrom(var3);
      }
   }

   private boolean isNarrowingPrimitiveConvertible(IType var1, IType var2) {
      return PRIMITIVE_NARROWING_CONVERSIONS.containsKey(rawTypeOf(var1).getDescriptor() + rawTypeOf(var2).getDescriptor());
   }

   private boolean tryNarrowingPrimitiveConversion(Java.Locatable var1, IType var2, IType var3) {
      if (var2 instanceof IClass && var3 instanceof IClass) {
         IClass var4 = (IClass)var2;
         IClass var5 = (IClass)var3;
         int[] var6 = PRIMITIVE_NARROWING_CONVERSIONS.get(var4.getDescriptor() + var5.getDescriptor());
         if (var6 == null) {
            return false;
         }

         this.addLineNumberOffset(var1);

         for (int var10 : var6) {
            this.write(var10);
         }

         this.getCodeContext().popOperand();
         this.getCodeContext().pushOperand(var5.getDescriptor());
         return true;
      } else {
         return false;
      }
   }

   private boolean tryConstantAssignmentConversion(Java.Locatable var1, @Nullable Object var2, IType var3) {
      LOGGER.entering(null, "tryConstantAssignmentConversion", new Object[]{var1, var2, var3});
      int var4;
      if (var2 instanceof Byte) {
         var4 = (Byte)var2;
      } else if (var2 instanceof Short) {
         var4 = (Short)var2;
      } else if (var2 instanceof Integer) {
         var4 = (Integer)var2;
      } else {
         if (!(var2 instanceof Character)) {
            return false;
         }

         var4 = (Character)var2;
      }

      if (var3 == IClass.BYTE) {
         return var4 >= -128 && var4 <= 127;
      }

      if (var3 == IClass.SHORT) {
         return var4 >= -32768 && var4 <= 32767;
      }

      if (var3 != IClass.CHAR) {
         IClassLoader var5 = this.iClassLoader;
         if (var3 == var5.TYPE_java_lang_Byte && var4 >= -128 && var4 <= 127) {
            this.boxingConversion(var1, IClass.BYTE, var3);
            return true;
         } else if (var3 == var5.TYPE_java_lang_Short && var4 >= -32768 && var4 <= 32767) {
            this.boxingConversion(var1, IClass.SHORT, var3);
            return true;
         } else if (var3 == var5.TYPE_java_lang_Character && var4 >= 0 && var4 <= 65535) {
            this.boxingConversion(var1, IClass.CHAR, var3);
            return true;
         } else {
            return false;
         }
      } else {
         return var4 >= 0 && var4 <= 65535;
      }
   }

   private boolean isNarrowingReferenceConvertible(IType var1, IType var2) throws CompileException {
      if (rawTypeOf(var1).isPrimitive()) {
         return false;
      }

      if (var1 == var2) {
         return false;
      }

      IClass var3 = rawTypeOf(var1);
      IClass var4 = rawTypeOf(var2);
      if (var3.isAssignableFrom(var4)) {
         return true;
      }

      if (var4.isInterface() && !var3.isFinal() && !var4.isAssignableFrom(var3)) {
         return true;
      }

      if (var1 == this.iClassLoader.TYPE_java_lang_Object && var4.isArray()) {
         return true;
      }

      if (var1 == this.iClassLoader.TYPE_java_lang_Object && var4.isInterface()) {
         return true;
      }

      if (var3.isInterface() && !var4.isFinal()) {
         return true;
      }

      if (var3.isInterface() && var4.isFinal() && var3.isAssignableFrom(var4)) {
         return true;
      }

      if (var3.isInterface() && var4.isInterface() && !var4.isAssignableFrom(var3)) {
         return true;
      }

      if (var3.isArray() && var4.isArray()) {
         IClass var5 = var3.getComponentType();
         assert var5 != null;
         IClass var6 = var4.getComponentType();
         assert var6 != null;
         if (this.isNarrowingPrimitiveConvertible(var5, var6) || this.isNarrowingReferenceConvertible(var5, var6)) {
            return true;
         }
      }

      return false;
   }

   private boolean tryNarrowingReferenceConversion(Java.Locatable var1, IType var2, IType var3) throws CompileException {
      if (!this.isNarrowingReferenceConvertible(var2, var3)) {
         return false;
      }

      this.checkcast(var1, var3);
      return true;
   }

   private boolean isCastReferenceConvertible(IType var1, IType var2) throws CompileException {
      return this.isIdentityConvertible(var1, var2) || this.isWideningReferenceConvertible(var1, var2) || this.isNarrowingReferenceConvertible(var1, var2);
   }

   @Nullable
   private IClass isBoxingConvertible(IType var1) {
      IClassLoader var2 = this.iClassLoader;
      if (var1 == IClass.BOOLEAN) {
         return var2.TYPE_java_lang_Boolean;
      } else if (var1 == IClass.BYTE) {
         return var2.TYPE_java_lang_Byte;
      } else if (var1 == IClass.CHAR) {
         return var2.TYPE_java_lang_Character;
      } else if (var1 == IClass.SHORT) {
         return var2.TYPE_java_lang_Short;
      } else if (var1 == IClass.INT) {
         return var2.TYPE_java_lang_Integer;
      } else if (var1 == IClass.LONG) {
         return var2.TYPE_java_lang_Long;
      } else if (var1 == IClass.FLOAT) {
         return var2.TYPE_java_lang_Float;
      } else {
         return var1 == IClass.DOUBLE ? var2.TYPE_java_lang_Double : null;
      }
   }

   private boolean tryBoxingConversion(Java.Locatable var1, IType var2, IType var3) {
      if (this.isBoxingConvertible(var2) == var3) {
         this.boxingConversion(var1, var2, var3);
         return true;
      } else {
         return false;
      }
   }

   private boolean isNullConvertible(IType var1, IType var2) {
      return var1 == IClass.NULL && var2 instanceof IClass && !((IClass)var2).isPrimitive();
   }

   private boolean tryNullConversion(IType var1, IType var2) {
      if (this.isNullConvertible(var1, var2)) {
         this.getCodeContext().popNullOperand();
         this.getCodeContext().pushOperand(rawTypeOf(var2).getDescriptor());
         return true;
      } else {
         return false;
      }
   }

   private void boxingConversion(Java.Locatable var1, IType var2, IType var3) {
      assert var3 instanceof IClass;
      IClass var4 = (IClass)var3;
      assert var2 instanceof IClass;
      IClass var5 = (IClass)var2;
      this.invoke(var1, 184, var4, "valueOf", new MethodDescriptor(var4.getDescriptor(), var5.getDescriptor()), false);
   }

   @Nullable
   private IClass isUnboxingConvertible(IType var1) {
      IClassLoader var2 = this.iClassLoader;
      if (var1 == var2.TYPE_java_lang_Boolean) {
         return IClass.BOOLEAN;
      } else if (var1 == var2.TYPE_java_lang_Byte) {
         return IClass.BYTE;
      } else if (var1 == var2.TYPE_java_lang_Character) {
         return IClass.CHAR;
      } else if (var1 == var2.TYPE_java_lang_Short) {
         return IClass.SHORT;
      } else if (var1 == var2.TYPE_java_lang_Integer) {
         return IClass.INT;
      } else if (var1 == var2.TYPE_java_lang_Long) {
         return IClass.LONG;
      } else if (var1 == var2.TYPE_java_lang_Float) {
         return IClass.FLOAT;
      } else {
         return var1 == var2.TYPE_java_lang_Double ? IClass.DOUBLE : null;
      }
   }

   private boolean isConvertibleToPrimitiveNumeric(IType var1) {
      if (var1 instanceof IClass && ((IClass)var1).isPrimitiveNumeric()) {
         return true;
      }

      IClass var2 = this.isUnboxingConvertible(var1);
      return var2 != null && var2.isPrimitiveNumeric();
   }

   private void unboxingConversion(Java.Locatable var1, IType var2, IClass var3) {
      assert var2 instanceof IClass;
      this.invoke(var1, 182, (IClass)var2, var3.toString() + "Value", new MethodDescriptor(var3.getDescriptor()), false);
   }

   @Nullable
   private IClass findTypeByFullyQualifiedName(Location var1, String[] var2) throws CompileException {
      String var3 = Java.join(var2, ".");

      while (true) {
         IClass var4 = this.findTypeByName(var1, var3);
         if (var4 != null) {
            return var4;
         }

         int var5 = var3.lastIndexOf(46);
         if (var5 == -1) {
            return null;
         }

         var3 = var3.substring(0, var5) + '$' + var3.substring(var5 + 1);
      }
   }

   private void ifNumeric(Java.Locatable var1, int var2, CodeContext.Offset var3, boolean var4) {
      assert var2 >= 0 && var2 <= 5;
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var5 = this.getCodeContext().peekOperand();
      if (var5 == ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO) {
         this.if_icmpxx(var1, !var4 ? var2 ^ 1 : var2, var3);
      } else {
         if (var5 != ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO
            && var5 != ClassFile.StackMapTableAttribute.FLOAT_VARIABLE_INFO
            && var5 != ClassFile.StackMapTableAttribute.DOUBLE_VARIABLE_INFO) {
            throw new InternalCompilerException(var1.getLocation(), "Unexpected computational type \"" + var5 + "\"");
         }

         this.cmp(var1, var2);
         this.ifxx(var1, !var4 ? var2 ^ 1 : var2, var3);
      }
   }

   private void aconstnull(Java.Locatable var1) {
      this.addLineNumberOffset(var1);
      this.write(1);
      this.getCodeContext().pushNullOperand();
   }

   private void add(Java.Locatable var1) {
      this.mulDivRemAddSub(var1, "+");
   }

   private void andOrXor(Java.Locatable var1, String var2) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().popIntOrLongOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var4 = this.getCodeContext().popIntOrLongOperand();
      assert var4 == var3;
      int var5 = (var2 == "&" ? 126 : (var2 == "|" ? 128 : (var2 == "^" ? 130 : Integer.MAX_VALUE)))
         + (var4 == ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO ? 1 : 0);
      this.addLineNumberOffset(var1);
      this.write(var5);
      this.getCodeContext().pushOperand(var4);
   }

   private void anewarray(Java.Locatable var1, IClass var2) {
      IClass var3 = this.iClassLoader.getArrayIClass(var2);
      this.addLineNumberOffset(var1);
      this.getCodeContext().popIntOperand();
      this.write(189);
      this.writeConstantClassInfo(var2);
      this.getCodeContext().pushObjectOperand(var3.getDescriptor());
   }

   private void arraylength(Java.Locatable var1) {
      this.addLineNumberOffset(var1);

      try {
         this.getCodeContext().popObjectOperand();
         this.write(190);
         this.getCodeContext().pushIntOperand();
      } catch (AssertionError var3) {
         throw new InternalCompilerException(var1.getLocation(), null, var3);
      }
   }

   private void arraystore(Java.Locatable var1, IType var2) {
      this.addLineNumberOffset(var1);
      this.getCodeContext().popOperand();
      this.getCodeContext().popOperand();
      this.getCodeContext().popOperand();
      this.write(79 + ilfdabcs(rawTypeOf(var2)));
   }

   private void athrow(Java.Locatable var1) {
      this.addLineNumberOffset(var1);
      this.write(191);
      this.codeContext.currentInserter().setStackMap(null);
   }

   private void checkcast(Java.Locatable var1, IType var2) {
      IClass var3 = rawTypeOf(var2);
      this.addLineNumberOffset(var1);
      this.write(192);
      this.writeConstantClassInfo(var3);
      this.getCodeContext().popOperand();
      this.getCodeContext().pushObjectOperand(var3.getDescriptor());
   }

   private void cmp(Java.Locatable var1, int var2) {
      assert var2 >= 0 && var2 <= 5;
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().currentInserter().getStackMap().peekOperand();
      this.getCodeContext().popOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var4 = this.getCodeContext().currentInserter().getStackMap().peekOperand();
      this.getCodeContext().popOperand();
      if (var4 == ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO && var3 == ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO) {
         this.write(148);
      } else if (var4 == ClassFile.StackMapTableAttribute.FLOAT_VARIABLE_INFO && var3 == ClassFile.StackMapTableAttribute.FLOAT_VARIABLE_INFO) {
         this.write(var2 != 3 && var2 != 4 ? 150 : 149);
      } else {
         if (var4 != ClassFile.StackMapTableAttribute.DOUBLE_VARIABLE_INFO || var3 != ClassFile.StackMapTableAttribute.DOUBLE_VARIABLE_INFO) {
            throw new AssertionError(var4 + " and " + var3);
         }

         this.write(var2 != 3 && var2 != 4 ? 152 : 151);
      }

      this.getCodeContext().pushIntOperand();
   }

   private void dup(Java.Locatable var1) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var2 = this.getCodeContext().peekOperand();
      this.addLineNumberOffset(var1);
      this.write(var2.category() == 1 ? 89 : 92);
      this.getCodeContext().pushOperand(var2);
   }

   private void dup2(Java.Locatable var1) {
      this.addLineNumberOffset(var1);
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var2 = this.getCodeContext().popOperand();
      assert var2.category() == 1;
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().popOperand();
      assert var3.category() == 1;
      this.write(92);
      this.getCodeContext().pushOperand(var3);
      this.getCodeContext().pushOperand(var2);
      this.getCodeContext().pushOperand(var3);
      this.getCodeContext().pushOperand(var2);
   }

   private void dupn(Java.Locatable var1, int var2) {
      switch (var2) {
         case 0:
            break;
         case 1:
            this.dup(var1);
            break;
         case 2:
            this.dup2(var1);
            break;
         default:
            throw new AssertionError(var2);
      }
   }

   private void dupx(Java.Locatable var1) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var2 = this.getCodeContext().popOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().popOperand();
      this.addLineNumberOffset(var1);
      this.write(var2.category() == 1 ? (var3.category() == 1 ? 90 : 91) : (var3.category() == 1 ? 93 : 94));
      this.getCodeContext().pushOperand(var2);
      this.getCodeContext().pushOperand(var3);
      this.getCodeContext().pushOperand(var2);
   }

   private void dupx2(Java.Locatable var1) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var2 = this.getCodeContext().popOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().popOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var4 = this.getCodeContext().popOperand();
      assert var3.category() == 1;
      assert var4.category() == 1;
      this.addLineNumberOffset(var1);
      this.write(var2.category() == 1 ? 91 : 94);
      this.getCodeContext().pushOperand(var2);
      this.getCodeContext().pushOperand(var4);
      this.getCodeContext().pushOperand(var3);
      this.getCodeContext().pushOperand(var2);
   }

   private void dupxx(Java.Locatable var1, int var2) {
      switch (var2) {
         case 0:
            this.dup(var1);
            break;
         case 1:
            this.dupx(var1);
            break;
         case 2:
            this.dupx2(var1);
            break;
         default:
            throw new AssertionError(var2);
      }
   }

   private void getfield(Java.Locatable var1, IClass.IField var2) throws CompileException {
      this.getfield(var1, var2.getDeclaringIClass(), var2.getName(), var2.getType(), var2.isStatic());
   }

   private void getfield(Java.Locatable var1, IClass var2, String var3, IClass var4, boolean var5) {
      this.addLineNumberOffset(var1);
      if (var5) {
         this.write(178);
      } else {
         this.write(180);
         this.getCodeContext().popOperand();
      }

      this.writeConstantFieldrefInfo(var2, var3, var4);
      this.getCodeContext().pushOperand(var4.getDescriptor());
   }

   private void gotO(Java.Locatable var1, CodeContext.Offset var2) {
      assert var2 instanceof CodeContext.BasicBlock;
      this.getCodeContext().writeBranch(167, var2);
      this.getCodeContext().currentInserter().setStackMap(null);
   }

   private void if_acmpxx(Java.Locatable var1, int var2, CodeContext.Offset var3) {
      assert var2 == 0 || var2 == 1 : var2;
      this.addLineNumberOffset(var1);
      this.getCodeContext().writeBranch(165 + var2, var3);
      this.getCodeContext().popReferenceOperand();
      this.getCodeContext().popReferenceOperand();
      var3.setStackMap(this.getCodeContext().currentInserter().getStackMap());
   }

   private void if_icmpxx(Java.Locatable var1, int var2, CodeContext.Offset var3) {
      assert var2 >= 0 && var2 <= 5;
      assert var3 instanceof CodeContext.BasicBlock;
      this.addLineNumberOffset(var1);
      this.getCodeContext().writeBranch(159 + var2, var3);
      this.getCodeContext().popIntOperand();
      this.getCodeContext().popIntOperand();
      var3.setStackMap(this.getCodeContext().currentInserter().getStackMap());
   }

   private void ifnonnull(Java.Locatable var1, CodeContext.Offset var2) {
      this.getCodeContext().writeBranch(199, var2);
      this.getCodeContext().popReferenceOperand();
      var2.setStackMap(this.getCodeContext().currentInserter().getStackMap());
   }

   private void ifnull(Java.Locatable var1, CodeContext.Offset var2) {
      this.getCodeContext().writeBranch(198, var2);
      this.getCodeContext().popReferenceOperand();
      var2.setStackMap(this.getCodeContext().currentInserter().getStackMap());
   }

   private void ifxx(Java.Locatable var1, int var2, CodeContext.Offset var3) {
      assert var2 >= 0 && var2 <= 5;
      this.addLineNumberOffset(var1);
      this.getCodeContext().writeBranch(153 + var2, var3);
      this.getCodeContext().popIntOperand();
      var3.setStackMap(this.getCodeContext().currentInserter().getStackMap());
   }

   private void iinc(Java.Locatable var1, Java.LocalVariable var2, String var3) {
      this.addLineNumberOffset(var1);
      if (var2.getSlotIndex() > 255) {
         this.write(196);
         this.write(132);
         this.writeShort(var2.getSlotIndex());
         this.writeShort(var3 == "++" ? 1 : -1);
      } else {
         this.write(132);
         this.writeByte(var2.getSlotIndex());
         this.writeByte(var3 == "++" ? 1 : -1);
      }
   }

   private void instanceoF(Java.Locatable var1, IType var2) {
      this.addLineNumberOffset(var1);
      this.getCodeContext().popReferenceOperand();
      this.write(193);
      this.writeConstantClassInfo(rawTypeOf(var2));
      this.getCodeContext().pushIntOperand();
   }

   private void invoke(Java.Locatable var1, int var2, IClass var3, String var4, MethodDescriptor var5, boolean var6) {
      this.addLineNumberOffset(var1);

      for (int var7 = var5.parameterFds.length - 1; var7 >= 0; var7--) {
         this.getCodeContext().popOperandAssignableTo(var5.parameterFds[var7]);
      }

      if (var2 == 185 || var2 == 183 || var2 == 182) {
         this.getCodeContext().popObjectOrUninitializedOrUninitializedThisOperand();
      }

      this.write(var2);
      if (var6) {
         this.writeConstantInterfaceMethodrefInfo(var3, var4, var5);
      } else {
         this.writeConstantMethodrefInfo(var3, var4, var5);
      }

      switch (var2) {
         case 182:
         case 183:
         case 184:
            break;
         case 185:
            short var12 = 1;

            for (String var11 : var5.parameterFds) {
               var12 += Descriptor.size(var11);
            }

            this.writeByte(var12);
            this.writeByte(0);
            break;
         case 186:
            this.writeByte(0);
            this.writeByte(0);
            break;
         default:
            throw new AssertionError(var2);
      }

      if (!var5.returnFd.equals("V")) {
         this.getCodeContext().pushOperand(var5.returnFd);
      }
   }

   private void l2i(Java.Locatable var1) {
      this.addLineNumberOffset(var1);
      this.getCodeContext().popLongOperand();
      this.write(136);
      this.getCodeContext().pushIntOperand();
   }

   private IType load(Java.Locatable var1, Java.LocalVariable var2) {
      this.load(var1, var2.type, var2.getSlotIndex());
      return var2.type;
   }

   private void load(Java.Locatable var1, IType var2, int var3) {
      assert var3 >= 0 && var3 <= 65535;
      this.addLineNumberOffset(var1);
      IClass var4 = rawTypeOf(var2);
      if (var3 <= 3) {
         this.write(26 + 4 * ilfda(var4) + var3);
      } else if (var3 <= 255) {
         this.write(21 + ilfda(var4));
         this.write(var3);
      } else {
         this.write(196);
         this.write(21 + ilfda(var4));
         this.writeUnsignedShort(var3);
      }

      ClassFile.StackMapTableAttribute.VerificationTypeInfo var5 = this.getLocalVariableTypeInfo((short)var3);
      this.getCodeContext().pushOperand(var5);
   }

   private void lookupswitch(Java.Locatable var1, SortedMap<Integer, CodeContext.Offset> var2, CodeContext.Offset var3) {
      CodeContext.Offset var4 = this.getCodeContext().newOffset();
      this.addLineNumberOffset(var1);
      this.getCodeContext().popIntOperand();
      StackMap var5 = this.getCodeContext().currentInserter().getStackMap();
      this.write(171);
      new Java.Padder(this.getCodeContext()).set();
      var3.setStackMap(var5);
      this.writeOffset(var4, var3);
      this.writeInt(var2.size());

      for (Entry var7 : var2.entrySet()) {
         Integer var8 = (Integer)var7.getKey();
         CodeContext.Offset var9 = (CodeContext.Offset)var7.getValue();
         var9.setStackMap(var5);
         this.writeInt(var8);
         this.writeOffset(var4, var9);
      }
   }

   private void monitorenter(Java.Locatable var1) {
      this.addLineNumberOffset(var1);
      this.getCodeContext().popReferenceOperand();
      this.write(194);
   }

   private void monitorexit(Java.Locatable var1) {
      this.addLineNumberOffset(var1);
      this.getCodeContext().popReferenceOperand();
      this.write(195);
   }

   private void mulDivRemAddSub(Java.Locatable var1, String var2) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().popOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var4 = this.getCodeContext().popOperand();
      assert var4 == var3 : var4 + " vs. " + var3;
      int var5 = (var2 == "*" ? 104 : (var2 == "/" ? 108 : (var2 == "%" ? 112 : (var2 == "+" ? 96 : (var2 == "-" ? 100 : Integer.MAX_VALUE))))) + ilfd(var4);
      this.addLineNumberOffset(var1);
      this.write(var5);
      this.getCodeContext().pushOperand(var4);
   }

   private void multianewarray(Java.Locatable var1, int var2, int var3, IType var4) {
      IClass var5 = this.iClassLoader.getArrayIClass(rawTypeOf(var4), var2 + var3);
      this.addLineNumberOffset(var1);

      for (int var6 = 0; var6 < var2; var6++) {
         this.getCodeContext().popIntOperand();
      }

      this.write(197);
      this.writeConstantClassInfo(var5);
      this.writeByte(var2);
      this.getCodeContext().pushObjectOperand(var5.getDescriptor());
   }

   private void neg(Java.Locatable var1, IClass var2) {
      this.addLineNumberOffset(var1);
      this.write(116 + ilfd(var2));
   }

   private void neW(Java.Locatable var1, IType var2) {
      this.addLineNumberOffset(var1);
      this.getCodeContext().pushUninitializedOperand();
      this.write(187);
      this.writeConstantClassInfo(rawTypeOf(var2));
   }

   private void newarray(Java.Locatable var1, IType var2) {
      IClass var3 = this.iClassLoader.getArrayIClass(rawTypeOf(var2));
      this.addLineNumberOffset(var1);
      this.getCodeContext().popIntOperand();
      this.write(188);
      this.writeByte(
         var2 == IClass.BOOLEAN
            ? 4
            : (
               var2 == IClass.CHAR
                  ? 5
                  : (
                     var2 == IClass.FLOAT
                        ? 6
                        : (
                           var2 == IClass.DOUBLE
                              ? 7
                              : (var2 == IClass.BYTE ? 8 : (var2 == IClass.SHORT ? 9 : (var2 == IClass.INT ? 10 : (var2 == IClass.LONG ? 11 : -1))))
                        )
                  )
            )
      );
      this.getCodeContext().pushObjectOperand(var3.getDescriptor());
   }

   private void pop(Java.Locatable var1, IType var2) {
      if (var2 != IClass.VOID) {
         this.addLineNumberOffset(var1);
         this.write(var2 != IClass.LONG && var2 != IClass.DOUBLE ? 87 : 88);
         this.getCodeContext().popOperand(rawTypeOf(var2).getDescriptor());
      }
   }

   private void putfield(Java.Locatable var1, IClass.IField var2) throws CompileException {
      this.addLineNumberOffset(var1);
      this.getCodeContext().popOperand();
      if (var2.isStatic()) {
         this.write(179);
      } else {
         this.write(181);
         this.getCodeContext().popOperand();
      }

      this.writeConstantFieldrefInfo(var2.getDeclaringIClass(), var2.getName(), var2.getType());
   }

   private void returN(Java.Locatable var1) {
      this.addLineNumberOffset(var1);
      this.write(177);
      this.codeContext.currentInserter().setStackMap(null);
   }

   private void shift(Java.Locatable var1, String var2) {
      this.getCodeContext().popIntOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().popIntOrLongOperand();
      int var4 = var2 == "<<" ? 120 : (var2 == ">>" ? 122 : (var2 == ">>>" ? 124 : Integer.MAX_VALUE));
      int var5 = var4 + il(var3);
      this.addLineNumberOffset(var1);
      this.write(var5);
      this.getCodeContext().pushOperand(var3);
   }

   private void store(Java.Locatable var1, Java.LocalVariable var2) {
      this.store(var1, var2.type, var2.getSlotIndex());
   }

   private void store(Java.Locatable var1, IType var2, short var3) {
      this.addLineNumberOffset(var1);
      if (var3 <= 3) {
         this.write(59 + 4 * ilfda(var2) + var3);
      } else if (var3 <= 255) {
         this.write(54 + ilfda(var2));
         this.write(var3);
      } else {
         this.write(196);
         this.write(54 + ilfda(var2));
         this.writeUnsignedShort(var3);
      }

      this.getCodeContext().popOperand();
      this.updateLocalVariableInCurrentStackMap(var3, this.verificationTypeInfo(var2));
   }

   private void sub(Java.Locatable var1) {
      this.mulDivRemAddSub(var1, "-");
   }

   private void swap(Java.Locatable var1) {
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var2 = this.getCodeContext().popOperand();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo var3 = this.getCodeContext().popOperand();
      this.addLineNumberOffset(var1);
      this.write(95);
      this.getCodeContext().pushOperand(var2);
      this.getCodeContext().pushOperand(var3);
   }

   private void tableswitch(Java.Locatable var1, SortedMap<Integer, CodeContext.Offset> var2, CodeContext.Offset var3) {
      assert var3 instanceof CodeContext.BasicBlock;
      CodeContext.Offset var4 = this.getCodeContext().newOffset();
      int var5 = (Integer)var2.firstKey();
      int var6 = (Integer)var2.lastKey();
      this.addLineNumberOffset(var1);
      this.getCodeContext().popIntOperand();
      StackMap var7 = this.getCodeContext().currentInserter().getStackMap();
      this.write(170);
      new Java.Padder(this.getCodeContext()).set();
      var3.setStackMap(var7);
      this.writeOffset(var4, var3);
      this.writeInt(var5);
      this.writeInt(var6);
      int var8 = var5;

      for (Entry var10 : var2.entrySet()) {
         int var11 = (Integer)var10.getKey();
         CodeContext.Offset var12 = (CodeContext.Offset)var10.getValue();
         assert var12 instanceof CodeContext.BasicBlock;
         var12.setStackMap(var7);

         while (var8 < var11) {
            this.writeOffset(var4, var3);
            var8++;
         }

         this.writeOffset(var4, var12);
         var8++;
      }
   }

   private void xaload(Java.Locatable var1, IType var2) {
      this.addLineNumberOffset(var1);
      IClass var3 = rawTypeOf(var2);
      this.getCodeContext().popIntOperand();
      this.getCodeContext().popReferenceOperand();
      this.write(46 + ilfdabcs(var3));
      this.getCodeContext().pushOperand(var3.getDescriptor());
   }

   private void xor(Java.Locatable var1, int var2) {
      if (var2 != 130 && var2 != 131) {
         throw new AssertionError(var2);
      }

      this.addLineNumberOffset(var1);
      this.write(var2);
      this.getCodeContext().popOperand();
   }

   private void xreturn(Java.Locatable var1, IType var2) {
      this.addLineNumberOffset(var1);
      this.write(172 + ilfda(var2));
      this.codeContext.currentInserter().setStackMap(null);
   }

   private static int ilfd(IType var0) {
      if (var0 == IClass.BYTE || var0 == IClass.CHAR || var0 == IClass.INT || var0 == IClass.SHORT || var0 == IClass.BOOLEAN) {
         return 0;
      } else if (var0 == IClass.LONG) {
         return 1;
      } else if (var0 == IClass.FLOAT) {
         return 2;
      } else if (var0 == IClass.DOUBLE) {
         return 3;
      } else {
         throw new InternalCompilerException("Unexpected type \"" + var0 + "\"");
      }
   }

   private static int ilfd(ClassFile.StackMapTableAttribute.VerificationTypeInfo var0) {
      if (var0 == ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO) {
         return 0;
      } else if (var0 == ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO) {
         return 1;
      } else if (var0 == ClassFile.StackMapTableAttribute.FLOAT_VARIABLE_INFO) {
         return 2;
      } else if (var0 == ClassFile.StackMapTableAttribute.DOUBLE_VARIABLE_INFO) {
         return 3;
      } else {
         throw new InternalCompilerException("Unexpected type \"" + var0 + "\"");
      }
   }

   private static int ilfda(IType var0) {
      return !isPrimitive(var0) ? 4 : ilfd(var0);
   }

   private static int il(ClassFile.StackMapTableAttribute.VerificationTypeInfo var0) {
      if (var0 == ClassFile.StackMapTableAttribute.INTEGER_VARIABLE_INFO) {
         return 0;
      } else if (var0 == ClassFile.StackMapTableAttribute.LONG_VARIABLE_INFO) {
         return 1;
      } else {
         throw new AssertionError(var0);
      }
   }

   private static int ilfdabcs(IClass var0) {
      if (var0 == IClass.INT) {
         return 0;
      } else if (var0 == IClass.LONG) {
         return 1;
      } else if (var0 == IClass.FLOAT) {
         return 2;
      } else if (var0 == IClass.DOUBLE) {
         return 3;
      } else if (!var0.isPrimitive()) {
         return 4;
      } else if (var0 == IClass.BOOLEAN) {
         return 5;
      } else if (var0 == IClass.BYTE) {
         return 5;
      } else if (var0 == IClass.CHAR) {
         return 6;
      } else if (var0 == IClass.SHORT) {
         return 7;
      } else {
         throw new InternalCompilerException("Unexpected type \"" + var0 + "\"");
      }
   }

   @Nullable
   private IClass.IField findIField(IClass var1, String var2, Location var3) throws CompileException {
      IClass.IField var4 = var1.getDeclaredIField(var2);
      if (var4 != null) {
         return var4;
      }

      IClass var5 = var1.getSuperclass();
      if (var5 != null) {
         var4 = this.findIField(var5, var2, var3);
      }

      IClass[] var11 = var1.getInterfaces();

      for (IClass var9 : var11) {
         IClass.IField var10 = this.findIField(var9, var2, var3);
         if (var10 != null) {
            if (var4 != null) {
               throw new CompileException(
                  "Access to field \""
                     + var2
                     + "\" is ambiguous - both \""
                     + var4.getDeclaringIClass()
                     + "\" and \""
                     + var10.getDeclaringIClass()
                     + "\" declare it",
                  var3
               );
            }

            var4 = var10;
         }
      }

      return var4;
   }

   @Nullable
   private IClass findMemberType(IType var1, String var2, @Nullable Java.TypeArgument[] var3, Location var4) throws CompileException {
      IClass[] var5 = rawTypeOf(var1).findMemberType(var2);
      if (var5.length == 0) {
         return null;
      }

      if (var5.length == 1) {
         return var5[0];
      }

      StringBuilder var6 = new StringBuilder("Type \"").append(var2).append("\" is ambiguous: ").append(var5[0]);

      for (int var7 = 1; var7 < var5.length; var7++) {
         var6.append(" vs. ").append(var5[var7].toString());
      }

      this.compileError(var6.toString(), var4);
      return var5[0];
   }

   @Nullable
   public IClass findClass(String var1) {
      Java.AbstractCompilationUnit var2 = this.abstractCompilationUnit;
      if (!(var2 instanceof Java.CompilationUnit)) {
         return null;
      }

      Java.CompilationUnit var3 = (Java.CompilationUnit)var2;
      Java.PackageDeclaration var4 = var3.packageDeclaration;
      if (var4 != null) {
         String var5 = var4.packageName;
         if (!var1.startsWith(var5 + '.')) {
            return null;
         }

         var1 = var1.substring(var5.length() + 1);
      }

      Java.NamedTypeDeclaration var8 = var3.getPackageMemberTypeDeclaration(var1);
      if (var8 == null) {
         int var6 = var1.indexOf(36);
         if (var6 == -1) {
            return null;
         }

         StringTokenizer var7 = new StringTokenizer(var1, "$");
         var8 = var3.getPackageMemberTypeDeclaration(var7.nextToken());
         if (var8 == null) {
            return null;
         }

         while (var7.hasMoreTokens()) {
            var8 = var8.getMemberTypeDeclaration(var7.nextToken());
            if (var8 == null) {
               return null;
            }
         }
      }

      return this.resolve(var8);
   }

   private void compileError(String var1) throws CompileException {
      this.compileError(var1, null);
   }

   private void compileError(String var1, @Nullable Location var2) throws CompileException {
      this.compileErrorCount++;
      if (this.compileErrorHandler != null) {
         this.compileErrorHandler.handleError(var1, var2);
      } else {
         throw new CompileException(var1, var2);
      }
   }

   private void warning(String var1, String var2, @Nullable Location var3) throws CompileException {
      if (this.warningHandler != null) {
         this.warningHandler.handleWarning(var1, var2, var3);
      }
   }

   public void setCompileErrorHandler(@Nullable ErrorHandler var1) {
      this.compileErrorHandler = var1;
   }

   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.warningHandler = var1;
   }

   @Nullable
   private CodeContext replaceCodeContext(@Nullable CodeContext var1) {
      CodeContext var2 = this.codeContext;
      this.codeContext = var1;
      return var2;
   }

   private void addLineNumberOffset(Java.Locatable var1) {
      this.getCodeContext().addLineNumberOffset(var1.getLocation().getLineNumber());
   }

   private void write(int var1) {
      this.getCodeContext().write((byte)var1);
   }

   private void writeByte(int var1) {
      if (var1 > 255) {
         throw new InternalCompilerException("Byte value out of legal range");
      }

      this.getCodeContext().write((byte)var1);
   }

   private void writeShort(int var1) {
      if (var1 >= -32768 && var1 <= 32767) {
         this.getCodeContext().write((byte)(var1 >> 8), (byte)var1);
      } else {
         throw new InternalCompilerException("Short value out of legal range");
      }
   }

   private void writeUnsignedShort(int var1) {
      if (var1 >= 0 && var1 <= 65535) {
         this.getCodeContext().write((byte)(var1 >> 8), (byte)var1);
      } else {
         throw new InternalCompilerException("Unsigned short value out of legal range");
      }
   }

   private void writeInt(int var1) {
      this.getCodeContext().write((byte)(var1 >> 24), (byte)(var1 >> 16), (byte)(var1 >> 8), (byte)var1);
   }

   private void writeLdc(short var1) {
      if (var1 >= 0 && var1 <= 255) {
         this.write(18);
         this.write(var1);
      } else {
         this.write(19);
         this.writeShort(var1);
      }
   }

   private void writeLdc2(short var1) {
      this.write(20);
      this.getCodeContext().writeShort(var1);
   }

   private void invokeMethod(Java.Locatable var1, IClass.IMethod var2) throws CompileException {
      if (this.getTargetVersion() < 8 && var2.isStatic() && var2.getDeclaringIClass().isInterface()) {
         this.compileError("Invocation of static interface methods only available for target version 8+", var1.getLocation());
      }

      int var3 = var2.isStatic() ? 184 : (var2.getDeclaringIClass().isInterface() ? 185 : 182);
      boolean var4 = var2.getDeclaringIClass().isInterface();
      this.invoke(var1, var3, var2.getDeclaringIClass(), var2.getName(), var2.getDescriptor(), var4);
   }

   private void invokeConstructor(Java.Locatable var1, IClass.IConstructor var2) throws CompileException {
      this.invoke(var1, 183, var2.getDeclaringIClass(), "<init>", var2.getDescriptor(), false);
   }

   private void writeOffset(CodeContext.Offset var1, CodeContext.Offset var2) {
      this.getCodeContext().writeOffset(var1, var2);
   }

   private short addConstantStringInfo(String var1) {
      return this.getCodeContext().getClassFile().addConstantStringInfo(var1);
   }

   private short addConstantIntegerInfo(int var1) {
      return this.getCodeContext().getClassFile().addConstantIntegerInfo(var1);
   }

   private short addConstantLongInfo(long var1) {
      return this.getCodeContext().getClassFile().addConstantLongInfo(var1);
   }

   private short addConstantFloatInfo(float var1) {
      return this.getCodeContext().getClassFile().addConstantFloatInfo(var1);
   }

   private short addConstantDoubleInfo(double var1) {
      return this.getCodeContext().getClassFile().addConstantDoubleInfo(var1);
   }

   private short addConstantClassInfo(IClass var1) {
      return this.getCodeContext().getClassFile().addConstantClassInfo(var1.getDescriptor());
   }

   private short addConstantFieldrefInfo(IClass var1, String var2, IClass var3) {
      return this.getCodeContext().getClassFile().addConstantFieldrefInfo(var1.getDescriptor(), var2, var3.getDescriptor());
   }

   private short addConstantMethodrefInfo(IClass var1, String var2, String var3) {
      return this.getCodeContext().getClassFile().addConstantMethodrefInfo(var1.getDescriptor(), var2, var3);
   }

   private short addConstantInterfaceMethodrefInfo(IClass var1, String var2, String var3) {
      return this.getCodeContext().getClassFile().addConstantInterfaceMethodrefInfo(var1.getDescriptor(), var2, var3);
   }

   private void writeConstantClassInfo(IClass var1) {
      this.writeShort(this.addConstantClassInfo(var1));
   }

   private void writeConstantFieldrefInfo(IClass var1, String var2, IClass var3) {
      this.writeShort(this.addConstantFieldrefInfo(var1, var2, var3));
   }

   private void writeConstantMethodrefInfo(IClass var1, String var2, MethodDescriptor var3) {
      this.writeShort(this.addConstantMethodrefInfo(var1, var2, var3.toString()));
   }

   private void writeConstantInterfaceMethodrefInfo(IClass var1, String var2, MethodDescriptor var3) {
      this.writeShort(this.addConstantInterfaceMethodrefInfo(var1, var2, var3.toString()));
   }

   private CodeContext.Offset getWhereToBreak(Java.BreakableStatement var1) {
      CodeContext.BasicBlock var2 = var1.whereToBreak;
      if (var2 != null) {
         StackMap var3 = this.codeContext.currentInserter().getStackMap();
         var2.setStackMap();
         this.codeContext.currentInserter().setStackMap(var3);
         return var2;
      } else {
         var2 = this.getCodeContext().new BasicBlock();
         var2.setStackMap(this.codeContext.currentInserter().getStackMap());
         return var1.whereToBreak = var2;
      }
   }

   private Java.TypeBodyDeclaration getDeclaringTypeBodyDeclaration(Java.QualifiedThisReference var1) throws CompileException {
      if (var1.declaringTypeBodyDeclaration != null) {
         return var1.declaringTypeBodyDeclaration;
      }

      Java.Scope var2 = var1.getEnclosingScope();

      while (!(var2 instanceof Java.TypeBodyDeclaration)) {
         var2 = var2.getEnclosingScope();
      }

      Java.TypeBodyDeclaration var3 = (Java.TypeBodyDeclaration)var2;
      if (isStaticContext(var3)) {
         this.compileError("No current instance available in static method", var1.getLocation());
      }

      var1.declaringClass = (Java.AbstractClassDeclaration)var3.getDeclaringType();
      return var1.declaringTypeBodyDeclaration = var3;
   }

   private Java.AbstractClassDeclaration getDeclaringClass(Java.QualifiedThisReference var1) throws CompileException {
      if (var1.declaringClass != null) {
         return var1.declaringClass;
      }

      this.getDeclaringTypeBodyDeclaration(var1);
      assert var1.declaringClass != null;
      return var1.declaringClass;
   }

   private void referenceThis(Java.Locatable var1, IClass var2) {
      this.load(var1, var2, 0);
   }

   private IClass newArray(Java.Locatable var1, int var2, int var3, IType var4) {
      IClass var5 = rawTypeOf(var4);
      if (var2 == 1 && var3 == 0 && var5.isPrimitive()) {
         this.newarray(var1, var4);
      } else if (var2 == 1) {
         this.anewarray(var1, this.iClassLoader.getArrayIClass(var5, var3));
      } else {
         this.multianewarray(var1, var2, var3, var4);
      }

      return this.iClassLoader.getArrayIClass(var5, var2 + var3);
   }

   private static String last(String[] var0) {
      if (var0.length == 0) {
         throw new IllegalArgumentException("SNO: Empty string array");
      } else {
         return var0[var0.length - 1];
      }
   }

   private static String[] allButLast(String[] var0) {
      if (var0.length == 0) {
         throw new IllegalArgumentException("SNO: Empty string array");
      }

      String[] var1 = new String[var0.length - 1];
      System.arraycopy(var0, 0, var1, 0, var1.length);
      return var1;
   }

   private static String[] concat(String[] var0, String var1) {
      String[] var2 = new String[var0.length + 1];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      var2[var0.length] = var1;
      return var2;
   }

   private static CompileException compileException(Java.Locatable var0, String var1) {
      return new CompileException(var1, var0.getLocation());
   }

   private static String unescape(String var0, @Nullable Location var1) throws CompileException {
      int var2 = var0.indexOf(92);
      if (var2 == -1) {
         return var0;
      }

      StringBuilder var3 = new StringBuilder().append(var0, 0, var2);

      while (var2 < var0.length()) {
         char var4 = var0.charAt(var2++);
         if (var4 != '\\') {
            var3.append(var4);
         } else {
            var4 = var0.charAt(var2++);
            int var5 = "btnfr\"'\\".indexOf(var4);
            if (var5 != -1) {
               var3.append("\b\t\n\f\r\"'\\".charAt(var5));
            } else {
               var5 = Character.digit(var4, 8);
               if (var5 == -1) {
                  throw new CompileException("Invalid escape sequence \"\\" + var4 + "\"", var1);
               }

               if (var2 < var0.length()) {
                  var4 = var0.charAt(var2);
                  int var6 = Character.digit(var4, 8);
                  if (var6 != -1) {
                     var5 = 8 * var5 + var6;
                     if (++var2 < var0.length() && var5 <= 31) {
                        var4 = var0.charAt(var2);
                        int var7 = Character.digit(var4, 8);
                        if (var7 != -1) {
                           var5 = 8 * var5 + var7;
                           var2++;
                        }
                     }
                  }
               }

               var3.append((char)var5);
            }
         }
      }

      return var3.toString();
   }

   private short accessFlags(Java.Modifier[] var1) throws CompileException {
      short var2 = 0;

      for (Java.Modifier var6 : var1) {
         if (var6 instanceof Java.AccessModifier) {
            String var7 = ((Java.AccessModifier)var6).keyword;
            if ("public".equals(var7)) {
               var2 |= 1;
            } else if ("private".equals(var7)) {
               var2 |= 2;
            } else if ("protected".equals(var7)) {
               var2 |= 4;
            } else if ("static".equals(var7)) {
               var2 |= 8;
            } else if ("final".equals(var7)) {
               var2 |= 16;
            } else if ("synchronized".equals(var7)) {
               var2 |= 32;
            } else if ("volatile".equals(var7)) {
               var2 |= 64;
            } else if ("transient".equals(var7)) {
               var2 |= 128;
            } else if ("native".equals(var7)) {
               var2 |= 256;
            } else if ("abstract".equals(var7)) {
               var2 |= 1024;
            } else if ("strictfp".equals(var7)) {
               var2 |= 2048;
            } else if (!"default".equals(var7)) {
               this.compileError("Invalid modifier \"" + var7 + "\"");
            }
         }
      }

      return (short)var2;
   }

   private static Java.Modifier[] accessModifiers(Location var0, String... var1) {
      Java.Modifier[] var2 = new Java.Modifier[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new Java.AccessModifier(var1[var3], var0);
      }

      return var2;
   }

   private static short changeAccessibility(short var0, short var1) {
      return (short)(var0 & -8 | var1);
   }

   private ClassFile.StackMapTableAttribute.VerificationTypeInfo getLocalVariableTypeInfo(short var1) {
      StackMap var2 = this.getCodeContext().currentInserter().getStackMap();
      assert var2 != null;
      int var3 = 0;

      for (ClassFile.StackMapTableAttribute.VerificationTypeInfo var7 : var2.locals()) {
         if (var3 == var1) {
            return var7;
         }

         var3 += var7.category();
      }

      throw new InternalCompilerException("Invalid local variable index " + var1);
   }

   private void updateLocalVariableInCurrentStackMap(short var1, ClassFile.StackMapTableAttribute.VerificationTypeInfo var2) {
      CodeContext.Inserter var3 = this.getCodeContext().currentInserter();
      ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var4 = var3.getStackMap().locals();
      int var5 = 0;

      for (int var6 = 0; var6 < var4.length; var6++) {
         ClassFile.StackMapTableAttribute.VerificationTypeInfo var7 = var4[var6];
         if (var5 == var1) {
            if (var2.equals(var7)) {
               return;
            }

            if (var7.category() == var2.category()) {
               var4[var6] = var2;
            } else if (var7.category() == 1 && var2.category() == 2) {
               assert var4[var6 + 1].category() == 1;
               var4[var6] = var2;
               System.arraycopy(var4, var6 + 2, var4, var6 + 1, var4.length - var6 - 2);
               var4 = Arrays.copyOf(var4, var4.length - 1);
            } else {
               if (var7.category() != 2 || var2.category() != 1) {
                  throw new AssertionError(var7.category() + " vs. " + var2.category());
               }

               var4 = Arrays.copyOf(var4, var4.length + 1);
               System.arraycopy(var4, var6 + 1, var4, var6 + 2, var4.length - var6 - 2);
               var4[var6] = var2;
               var4[var6 + 1] = ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO;
            }

            var3.setStackMap(new StackMap(var4, var3.getStackMap().operands()));
            return;
         }

         var5 += var7.category();
      }

      assert var5 <= var1;

      while (var5 < var1) {
         var3.setStackMap(var3.getStackMap().pushLocal(ClassFile.StackMapTableAttribute.TOP_VARIABLE_INFO));
         var5++;
      }

      var3.setStackMap(var3.getStackMap().pushLocal(var2));
   }

   static {
      fillConversionMap(
         new Object[]{
            new int[0],
            "BS",
            "BI",
            "SI",
            "CI",
            new int[]{133},
            "BJ",
            "SJ",
            "CJ",
            "IJ",
            new int[]{134},
            "BF",
            "SF",
            "CF",
            "IF",
            new int[]{137},
            "JF",
            new int[]{135},
            "BD",
            "SD",
            "CD",
            "ID",
            new int[]{138},
            "JD",
            new int[]{141},
            "FD"
         },
         PRIMITIVE_WIDENING_CONVERSIONS
      );
      fillConversionMap(
         new Object[]{
            new int[0],
            "BC",
            "SC",
            "CS",
            new int[]{145},
            "SB",
            "CB",
            "IB",
            new int[]{147},
            "IS",
            new int[]{146},
            "IC",
            new int[]{136, 145},
            "JB",
            new int[]{136, 147},
            "JS",
            "JC",
            new int[]{136},
            "JI",
            new int[]{139, 145},
            "FB",
            new int[]{139, 147},
            "FS",
            "FC",
            new int[]{139},
            "FI",
            new int[]{140},
            "FJ",
            new int[]{142, 145},
            "DB",
            new int[]{142, 147},
            "DS",
            "DC",
            new int[]{142},
            "DI",
            new int[]{143},
            "DJ",
            new int[]{144},
            "DF"
         },
         PRIMITIVE_NARROWING_CONVERSIONS
      );
   }

   public interface ClassFileConsumer {
      void consume(ClassFile var1) throws IOException;
   }

   interface Compilable {
      void compile() throws CompileException;
   }

   interface Compilable2 {
      boolean compile() throws CompileException;
   }

   public static class SimpleIField extends IClass.IField {
      private final String name;
      private final IClass type;

      public SimpleIField(IClass var1, String var2, IClass var3) {
         Objects.requireNonNull(var1);
         super();
         this.name = var2;
         this.type = var3;
      }

      @Override
      public Object getConstantValue() {
         return UnitCompiler.NOT_CONSTANT;
      }

      @Override
      public String getName() {
         return this.name;
      }

      @Override
      public IClass getType() {
         return this.type;
      }

      @Override
      public boolean isStatic() {
         return false;
      }

      @Override
      public Access getAccess() {
         return Access.DEFAULT;
      }

      @Override
      public IClass.IAnnotation[] getAnnotations() {
         return new IClass.IAnnotation[0];
      }
   }

   private enum SwitchKind {
      INT,
      ENUM,
      STRING;
   }
}
