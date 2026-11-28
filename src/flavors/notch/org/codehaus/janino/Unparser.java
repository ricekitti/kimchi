package org.codehaus.janino;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.Writer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.AutoIndentWriter;

public class Unparser implements AutoCloseable {
   private final Visitor.AbstractCompilationUnitVisitor<Void, RuntimeException> compilationUnitUnparser = new Visitor.AbstractCompilationUnitVisitor<Void, RuntimeException>(
      
   ) {
      @Nullable
      public Void visitCompilationUnit(Java.CompilationUnit var1) {
         Java.PackageDeclaration var2 = var1.packageDeclaration;
         if (var2 != null) {
            Unparser.this.pw.println();
            Unparser.this.pw.println("package " + var2.packageName + ';');
         }

         if (var1.importDeclarations.length > 0) {
            Unparser.this.pw.println();

            for (Java.AbstractCompilationUnit.ImportDeclaration var6 : var1.importDeclarations) {
               var6.accept(Unparser.this.importUnparser);
            }
         }

         for (Java.PackageMemberTypeDeclaration var8 : var1.packageMemberTypeDeclarations) {
            Unparser.this.pw.println();
            Unparser.this.unparseTypeDeclaration(var8);
            Unparser.this.pw.println();
         }

         return null;
      }

      @Nullable
      public Void visitModularCompilationUnit(Java.ModularCompilationUnit var1) {
         if (var1.importDeclarations.length > 0) {
            Unparser.this.pw.println();

            for (Java.AbstractCompilationUnit.ImportDeclaration var5 : var1.importDeclarations) {
               var5.accept(Unparser.this.importUnparser);
            }
         }

         Java.ModuleDeclaration var7 = var1.moduleDeclaration;
         Unparser.this.unparseModifiers(var7.modifiers);
         Unparser.this.pw.print(var7.isOpen ? "open module " : "module ");
         Unparser.this.pw.print(Java.join(var7.moduleName, "."));
         Unparser.this.pw.print("(");
         switch (var7.moduleDirectives.length) {
            case 0:
               break;
            case 1:
               var7.moduleDirectives[0].accept(Unparser.this.moduleDirectiveUnparser);
               break;
            default:
               Unparser.this.pw.println();
               Unparser.this.pw.print('�');

               for (Java.ModuleDirective var6 : var7.moduleDirectives) {
                  var6.accept(Unparser.this.moduleDirectiveUnparser);
                  Unparser.this.pw.println();
               }

               Unparser.this.pw.print('￼');
         }

         Unparser.this.pw.print(")");
         return null;
      }
   };
   private final Visitor.ModuleDirectiveVisitor<Void, RuntimeException> moduleDirectiveUnparser = new Visitor.ModuleDirectiveVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitRequiresModuleDirective(Java.RequiresModuleDirective var1) {
         Unparser.this.pw.print("requires ");
         Unparser.this.unparseModifiers(var1.requiresModifiers);
         Unparser.this.pw.print(Java.join(var1.moduleName, ".") + ';');
         return null;
      }

      @Nullable
      public Void visitExportsModuleDirective(Java.ExportsModuleDirective var1) {
         Unparser.this.pw.print("exports " + Java.join(var1.packageName, "."));
         if (var1.toModuleNames != null) {
            Unparser.this.pw.print(" to " + Java.join(var1.toModuleNames, ".", ", "));
         }

         Unparser.this.pw.print(";");
         return null;
      }

      @Nullable
      public Void visitOpensModuleDirective(Java.OpensModuleDirective var1) {
         Unparser.this.pw.print("opens " + Java.join(var1.packageName, "."));
         if (var1.toModuleNames != null) {
            Unparser.this.pw.print(" to " + Java.join(var1.toModuleNames, ".", ", "));
         }

         Unparser.this.pw.print(";");
         return null;
      }

      @Nullable
      public Void visitUsesModuleDirective(Java.UsesModuleDirective var1) {
         Unparser.this.pw.print("uses " + Java.join(var1.typeName, ".") + ';');
         return null;
      }

      @Nullable
      public Void visitProvidesModuleDirective(Java.ProvidesModuleDirective var1) {
         Unparser.this.pw.print("provides " + Java.join(var1.typeName, ".") + " with " + Java.join(var1.withTypeNames, ".", ", ") + ";");
         return null;
      }
   };
   private final Visitor.ImportVisitor<Void, RuntimeException> importUnparser = new Visitor.ImportVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitSingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) {
         Unparser.this.pw.println("import " + Java.join(var1.identifiers, ".") + ';');
         return null;
      }

      @Nullable
      public Void visitTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) {
         Unparser.this.pw.println("import " + Java.join(var1.identifiers, ".") + ".*;");
         return null;
      }

      @Nullable
      public Void visitSingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) {
         Unparser.this.pw.println("import static " + Java.join(var1.identifiers, ".") + ';');
         return null;
      }

      @Nullable
      public Void visitStaticImportOnDemandDeclaration(Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1) {
         Unparser.this.pw.println("import static " + Java.join(var1.identifiers, ".") + ".*;");
         return null;
      }
   };
   private final Visitor.TypeDeclarationVisitor<Void, RuntimeException> typeDeclarationUnparser = new Visitor.TypeDeclarationVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitLocalClassDeclaration(Java.LocalClassDeclaration var1) {
         Unparser.this.unparseNamedClassDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitPackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) {
         Unparser.this.unparseNamedClassDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitPackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) {
         Unparser.this.unparseInterfaceDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) {
         Unparser.this.unparseType(var1.baseType);
         Unparser.this.pw.println(" {");
         Unparser.this.pw.print('�');
         Unparser.this.unparseClassDeclarationBody(var1);
         Unparser.this.pw.print("￼}");
         return null;
      }

      @Nullable
      public Void visitEnumConstant(Java.EnumConstant var1) {
         Unparser.this.unparseAnnotations(var1.getAnnotations());
         Unparser.this.pw.append(var1.name);
         if (var1.arguments != null) {
            Unparser.this.unparseFunctionInvocationArguments(var1.arguments);
         }

         if (!Unparser.classDeclarationBodyIsEmpty(var1)) {
            Unparser.this.pw.println(" {");
            Unparser.this.pw.print('�');
            Unparser.this.unparseClassDeclarationBody(var1);
            Unparser.this.pw.print("￼}");
         }

         return null;
      }

      @Nullable
      public Void visitPackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) {
         Unparser.this.unparseEnumDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) {
         Unparser.this.unparseAnnotationTypeDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitPackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) {
         Unparser.this.unparseAnnotationTypeDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) {
         Unparser.this.unparseEnumDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) {
         Unparser.this.unparseInterfaceDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberClassDeclaration(Java.MemberClassDeclaration var1) {
         Unparser.this.unparseNamedClassDeclaration(var1);
         return null;
      }
   };
   private final Visitor.TypeBodyDeclarationVisitor<Void, RuntimeException> typeBodyDeclarationUnparser = new Visitor.TypeBodyDeclarationVisitor<Void, RuntimeException>(
      
   ) {
      @Nullable
      public Void visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) {
         Unparser.this.unparseEnumDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberClassDeclaration(Java.MemberClassDeclaration var1) {
         Unparser.this.unparseNamedClassDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) {
         Unparser.this.unparseInterfaceDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitFunctionDeclarator(Java.FunctionDeclarator var1) {
         Unparser.this.unparseFunctionDeclarator(var1);
         return null;
      }

      @Nullable
      public Void visitInitializer(Java.Initializer var1) {
         Unparser.this.unparseInitializer(var1);
         return null;
      }

      @Nullable
      public Void visitFieldDeclaration(Java.FieldDeclaration var1) {
         Unparser.this.unparseFieldDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) {
         Unparser.this.unparseAnnotationTypeDeclaration(var1);
         return null;
      }
   };
   private final Visitor.BlockStatementVisitor<Void, RuntimeException> blockStatementUnparser = new Visitor.BlockStatementVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitFieldDeclaration(Java.FieldDeclaration var1) {
         Unparser.this.unparseFieldDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitInitializer(Java.Initializer var1) {
         Unparser.this.unparseInitializer(var1);
         return null;
      }

      @Nullable
      public Void visitBlock(Java.Block var1) {
         Unparser.this.unparseBlock(var1);
         return null;
      }

      @Nullable
      public Void visitBreakStatement(Java.BreakStatement var1) {
         Unparser.this.pw.print("break");
         if (var1.label != null) {
            Unparser.this.pw.print(' ' + var1.label);
         }

         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitContinueStatement(Java.ContinueStatement var1) {
         Unparser.this.pw.print("continue");
         if (var1.label != null) {
            Unparser.this.pw.print(' ' + var1.label);
         }

         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitAssertStatement(Java.AssertStatement var1) {
         Unparser.this.pw.print("assert ");
         Unparser.this.unparseAtom(var1.expression1);
         Java.Rvalue var2 = var1.expression2;
         if (var2 != null) {
            Unparser.this.pw.print(" : ");
            Unparser.this.unparseAtom(var2);
         }

         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitDoStatement(Java.DoStatement var1) {
         Unparser.this.pw.print("do ");
         Unparser.this.unparseBlockStatement(var1.body);
         Unparser.this.pw.print("while (");
         Unparser.this.unparseAtom(var1.condition);
         Unparser.this.pw.print(");");
         return null;
      }

      @Nullable
      public Void visitEmptyStatement(Java.EmptyStatement var1) {
         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitExpressionStatement(Java.ExpressionStatement var1) {
         Unparser.this.unparseAtom(var1.rvalue);
         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitForStatement(Java.ForStatement var1) {
         Unparser.this.pw.print("for (");
         if (var1.init != null) {
            Unparser.this.unparseBlockStatement(var1.init);
         } else {
            Unparser.this.pw.print(';');
         }

         Java.Rvalue var2 = var1.condition;
         if (var2 != null) {
            Unparser.this.pw.print(' ');
            Unparser.this.unparseAtom(var2);
         }

         Unparser.this.pw.print(';');
         Java.Rvalue[] var3 = var1.update;
         if (var3 != null) {
            Unparser.this.pw.print(' ');

            for (int var4 = 0; var4 < var3.length; var4++) {
               if (var4 > 0) {
                  Unparser.this.pw.print(", ");
               }

               Unparser.this.unparseAtom(var3[var4]);
            }
         }

         Unparser.this.pw.print(") ");
         Unparser.this.unparseBlockStatement(var1.body);
         return null;
      }

      @Nullable
      public Void visitForEachStatement(Java.ForEachStatement var1) {
         Unparser.this.pw.print("for (");
         Unparser.this.unparseFormalParameter(var1.currentElement, false);
         Unparser.this.pw.print(" : ");
         Unparser.this.unparseAtom(var1.expression);
         Unparser.this.pw.print(") ");
         Unparser.this.unparseBlockStatement(var1.body);
         return null;
      }

      @Nullable
      public Void visitIfStatement(Java.IfStatement var1) {
         Unparser.this.pw.print("if (");
         Unparser.this.unparseAtom(var1.condition);
         Unparser.this.pw.print(") ");
         Unparser.this.unparseBlockStatement(var1.thenStatement);
         Java.BlockStatement var2 = var1.elseStatement;
         if (var2 != null) {
            Unparser.this.pw.println(" else");
            Unparser.this.unparseBlockStatement(var2);
         }

         return null;
      }

      @Nullable
      public Void visitLabeledStatement(Java.LabeledStatement var1) {
         Unparser.this.pw.println(var1.label + ':');
         Unparser.this.unparseBlockStatement(var1.body);
         return null;
      }

      @Nullable
      public Void visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) {
         Unparser.this.unparseTypeDeclaration(var1.lcd);
         return null;
      }

      @Nullable
      public Void visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) {
         Unparser.this.unparseModifiers(var1.modifiers);
         Unparser.this.unparseType(var1.type);
         Unparser.this.pw.print(' ');
         Unparser.this.pw.print('\uffff');
         Unparser.this.unparseVariableDeclarators(var1.variableDeclarators);
         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitReturnStatement(Java.ReturnStatement var1) {
         Unparser.this.pw.print("return");
         Java.Rvalue var2 = var1.returnValue;
         if (var2 != null) {
            Unparser.this.pw.print(' ');
            Unparser.this.unparseAtom(var2);
         }

         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitSwitchStatement(Java.SwitchStatement var1) {
         Unparser.this.pw.print("switch (");
         Unparser.this.unparseAtom(var1.condition);
         Unparser.this.pw.println(") {");

         for (Java.SwitchStatement.SwitchBlockStatementGroup var3 : var1.sbsgs) {
            Unparser.this.pw.print('￼');

            try {
               for (Java.Rvalue var5 : var3.caseLabels) {
                  Unparser.this.pw.print("case ");
                  Unparser.this.unparseAtom(var5);
                  Unparser.this.pw.println(':');
               }

               if (var3.hasDefaultLabel) {
                  Unparser.this.pw.println("default:");
               }
            } finally {
               Unparser.this.pw.print('�');
            }

            for (Java.BlockStatement var10 : var3.blockStatements) {
               Unparser.this.unparseBlockStatement(var10);
               Unparser.this.pw.println();
            }
         }

         Unparser.this.pw.print('}');
         return null;
      }

      @Nullable
      public Void visitSynchronizedStatement(Java.SynchronizedStatement var1) {
         Unparser.this.pw.print("synchronized (");
         Unparser.this.unparseAtom(var1.expression);
         Unparser.this.pw.print(") ");
         Unparser.this.unparseBlockStatement(var1.body);
         return null;
      }

      @Nullable
      public Void visitThrowStatement(Java.ThrowStatement var1) {
         Unparser.this.pw.print("throw ");
         Unparser.this.unparseAtom(var1.expression);
         Unparser.this.pw.print(';');
         return null;
      }

      @Nullable
      public Void visitTryStatement(Java.TryStatement var1) {
         Unparser.this.pw.print("try ");
         if (!var1.resources.isEmpty()) {
            Unparser.this.pw.print("(");
            Unparser.this.unparseResources(var1.resources.toArray(new Java.TryStatement.Resource[var1.resources.size()]));
            Unparser.this.pw.print(") ");
         }

         Unparser.this.unparseBlockStatement(var1.body);

         for (Java.CatchClause var3 : var1.catchClauses) {
            Unparser.this.pw.print(" catch (");
            Unparser.this.unparseCatchParameter(var3.catchParameter);
            Unparser.this.pw.print(") ");
            Unparser.this.unparseBlockStatement(var3.body);
         }

         Java.Block var4 = var1.finallY;
         if (var4 != null) {
            Unparser.this.pw.print(" finally ");
            Unparser.this.unparseBlockStatement(var4);
         }

         return null;
      }

      @Nullable
      public Void visitWhileStatement(Java.WhileStatement var1) {
         Unparser.this.pw.print("while (");
         Unparser.this.unparseAtom(var1.condition);
         Unparser.this.pw.print(") ");
         Unparser.this.unparseBlockStatement(var1.body);
         return null;
      }

      @Nullable
      public Void visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) {
         Unparser.this.pw.print("this");
         Unparser.this.unparseFunctionInvocationArguments(var1.arguments);
         return null;
      }

      @Nullable
      public Void visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) {
         if (var1.qualification != null) {
            Unparser.this.unparseLhs(var1.qualification, ".");
            Unparser.this.pw.print('.');
         }

         Unparser.this.pw.print("super");
         Unparser.this.unparseFunctionInvocationArguments(var1.arguments);
         return null;
      }
   };
   private final Visitor.AtomVisitor<Void, RuntimeException> atomUnparser = new Visitor.AtomVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitType(Java.Type var1) {
         Unparser.this.unparseType(var1);
         return null;
      }

      @Nullable
      public Void visitPackage(Java.Package var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitRvalue(Java.Rvalue var1) {
         Unparser.this.unparseRvalue(var1);
         return null;
      }

      @Nullable
      public Void visitConstructorInvocation(Java.ConstructorInvocation var1) {
         Unparser.this.unparseBlockStatement(var1);
         Unparser.this.pw.println(';');
         return null;
      }
   };
   private final Visitor.TypeVisitor<Void, RuntimeException> typeUnparser = new Visitor.TypeVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitArrayType(Java.ArrayType var1) {
         Unparser.this.unparseType(var1.componentType);
         Unparser.this.pw.print("[]");
         return null;
      }

      @Nullable
      public Void visitPrimitiveType(Java.PrimitiveType var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitReferenceType(Java.ReferenceType var1) {
         Unparser.this.unparseAnnotations(var1.annotations);
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitRvalueMemberType(Java.RvalueMemberType var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitSimpleType(Java.SimpleType var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }
   };
   private final Visitor.ArrayInitializerOrRvalueVisitor<Void, RuntimeException> arrayInitializerOrRvalueUnparser = new Visitor.ArrayInitializerOrRvalueVisitor<Void, RuntimeException>(
      
   ) {
      @Nullable
      public Void visitRvalue(Java.Rvalue var1) throws RuntimeException {
         Unparser.this.unparseAtom(var1);
         return null;
      }

      @Nullable
      public Void visitArrayInitializer(Java.ArrayInitializer var1) throws RuntimeException {
         if (var1.values.length == 0) {
            Unparser.this.pw.print("{}");
         } else {
            Unparser.this.pw.print("{ ");
            Unparser.this.unparseArrayInitializerOrRvalue(var1.values[0]);

            for (int var2 = 1; var2 < var1.values.length; var2++) {
               Unparser.this.pw.print(", ");
               Unparser.this.unparseArrayInitializerOrRvalue(var1.values[var2]);
            }

            Unparser.this.pw.print(" }");
         }

         return null;
      }
   };
   private final Visitor.RvalueVisitor<Void, RuntimeException> rvalueUnparser = new Visitor.RvalueVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitLvalue(Java.Lvalue var1) {
         Unparser.this.unparseLvalue(var1);
         return null;
      }

      @Nullable
      public Void visitMethodInvocation(Java.MethodInvocation var1) {
         if (var1.target != null) {
            Unparser.this.unparseLhs(var1.target, ".");
            Unparser.this.pw.print('.');
         }

         Unparser.this.pw.print(var1.methodName);
         Unparser.this.unparseFunctionInvocationArguments(var1.arguments);
         return null;
      }

      @Nullable
      public Void visitNewClassInstance(Java.NewClassInstance var1) {
         if (var1.qualification != null) {
            Unparser.this.unparseLhs(var1.qualification, ".");
            Unparser.this.pw.print('.');
         }

         assert var1.type != null;
         Unparser.this.pw.print("new " + var1.type.toString());
         Unparser.this.unparseFunctionInvocationArguments(var1.arguments);
         return null;
      }

      @Nullable
      public Void visitAssignment(Java.Assignment var1) {
         Unparser.this.unparseLhs(var1.lhs, var1.operator);
         Unparser.this.pw.print(' ' + var1.operator + ' ');
         Unparser.this.unparseRhs(var1.rhs, var1.operator);
         return null;
      }

      @Nullable
      public Void visitArrayLength(Java.ArrayLength var1) {
         Unparser.this.unparseLhs(var1.lhs, ".");
         Unparser.this.pw.print(".length");
         return null;
      }

      @Nullable
      public Void visitBinaryOperation(Java.BinaryOperation var1) {
         Unparser.this.unparseLhs(var1.lhs, var1.operator);
         Unparser.this.pw.print(' ' + var1.operator + ' ');
         Unparser.this.unparseRhs(var1.rhs, var1.operator);
         return null;
      }

      @Nullable
      public Void visitCast(Java.Cast var1) {
         Unparser.this.pw.print('(');
         Unparser.this.unparseType(var1.targetType);
         Unparser.this.pw.print(") ");
         Unparser.this.unparseRhs(var1.value, "cast");
         return null;
      }

      @Nullable
      public Void visitClassLiteral(Java.ClassLiteral var1) {
         Unparser.this.unparseType(var1.type);
         Unparser.this.pw.print(".class");
         return null;
      }

      @Nullable
      public Void visitConditionalExpression(Java.ConditionalExpression var1) {
         Unparser.this.unparseLhs(var1.lhs, "?:");
         Unparser.this.pw.print(" ? ");
         Unparser.this.unparseLhs(var1.mhs, "?:");
         Unparser.this.pw.print(" : ");
         Unparser.this.unparseRhs(var1.rhs, "?:");
         return null;
      }

      @Nullable
      public Void visitCrement(Java.Crement var1) {
         if (var1.pre) {
            Unparser.this.pw.print(var1.operator);
            Unparser.this.unparseUnaryOperation(var1.operand, var1.operator + "x");
         } else {
            Unparser.this.unparseUnaryOperation(var1.operand, "x" + var1.operator);
            Unparser.this.pw.print(var1.operator);
         }

         return null;
      }

      @Nullable
      public Void visitInstanceof(Java.Instanceof var1) {
         Unparser.this.unparseLhs(var1.lhs, "instanceof");
         Unparser.this.pw.print(" instanceof ");
         Unparser.this.unparseType(var1.rhs);
         return null;
      }

      @Nullable
      public Void visitIntegerLiteral(Java.IntegerLiteral var1) {
         Unparser.this.pw.print(var1.value);
         return null;
      }

      @Nullable
      public Void visitFloatingPointLiteral(Java.FloatingPointLiteral var1) {
         Unparser.this.pw.print(var1.value);
         return null;
      }

      @Nullable
      public Void visitBooleanLiteral(Java.BooleanLiteral var1) {
         Unparser.this.pw.print(var1.value);
         return null;
      }

      @Nullable
      public Void visitCharacterLiteral(Java.CharacterLiteral var1) {
         Unparser.this.pw.print(var1.value);
         return null;
      }

      @Nullable
      public Void visitStringLiteral(Java.StringLiteral var1) {
         Unparser.this.pw.print(var1.value);
         return null;
      }

      @Nullable
      public Void visitTextBlock(Java.TextBlock var1) {
         Unparser.this.pw.print(var1.value);
         return null;
      }

      @Nullable
      public Void visitNullLiteral(Java.NullLiteral var1) {
         Unparser.this.pw.print(var1.value);
         return null;
      }

      @Nullable
      public Void visitSimpleConstant(Java.SimpleConstant var1) {
         Unparser.this.pw.print("[" + var1.value + ']');
         return null;
      }

      @Nullable
      public Void visitNewArray(Java.NewArray var1) {
         Unparser.this.pw.print("new ");
         Unparser.this.unparseType(var1.type);

         for (Java.Rvalue var5 : var1.dimExprs) {
            Unparser.this.pw.print('[');
            Unparser.this.unparseAtom(var5);
            Unparser.this.pw.print(']');
         }

         for (int var6 = 0; var6 < var1.dims; var6++) {
            Unparser.this.pw.print("[]");
         }

         return null;
      }

      @Nullable
      public Void visitNewInitializedArray(Java.NewInitializedArray var1) {
         Unparser.this.pw.print("new ");
         Java.ArrayType var2 = var1.arrayType;
         assert var2 != null;
         Unparser.this.unparseType(var2);
         Unparser.this.pw.print(" ");
         Unparser.this.unparseArrayInitializerOrRvalue(var1.arrayInitializer);
         return null;
      }

      @Nullable
      public Void visitParameterAccess(Java.ParameterAccess var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitQualifiedThisReference(Java.QualifiedThisReference var1) {
         Unparser.this.unparseType(var1.qualification);
         Unparser.this.pw.print(".this");
         return null;
      }

      @Nullable
      public Void visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) {
         Unparser.this.pw.print("super." + var1.methodName);
         Unparser.this.unparseFunctionInvocationArguments(var1.arguments);
         return null;
      }

      @Nullable
      public Void visitThisReference(Java.ThisReference var1) {
         Unparser.this.pw.print("this");
         return null;
      }

      @Nullable
      public Void visitLambdaExpression(Java.LambdaExpression var1) {
         Unparser.this.unparseLambdaParameters(var1.parameters);
         Unparser.this.pw.print(" -> ");
         Unparser.this.unparseLambdaBody(var1.body);
         return null;
      }

      @Nullable
      public Void visitUnaryOperation(Java.UnaryOperation var1) {
         Unparser.this.pw.print(var1.operator);
         Unparser.this.unparseUnaryOperation(var1.operand, var1.operator + "x");
         return null;
      }

      @Nullable
      public Void visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) {
         if (var1.qualification != null) {
            Unparser.this.unparseLhs(var1.qualification, ".");
            Unparser.this.pw.print('.');
         }

         Unparser.this.pw.print("new " + var1.anonymousClassDeclaration.baseType.toString() + '(');

         for (int var2 = 0; var2 < var1.arguments.length; var2++) {
            if (var2 > 0) {
               Unparser.this.pw.print(", ");
            }

            Unparser.this.unparseAtom(var1.arguments[var2]);
         }

         Unparser.this.pw.println(") {");
         Unparser.this.pw.print('�');
         Unparser.this.unparseClassDeclarationBody(var1.anonymousClassDeclaration);
         Unparser.this.pw.print("￼}");
         return null;
      }

      @Nullable
      public Void visitMethodReference(Java.MethodReference var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitArrayCreationReference(Java.ArrayCreationReference var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }
   };
   private final Visitor.LvalueVisitor<Void, RuntimeException> lvalueUnparser = new Visitor.LvalueVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitAmbiguousName(Java.AmbiguousName var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitArrayAccessExpression(Java.ArrayAccessExpression var1) {
         Unparser.this.unparseLhs(var1.lhs, "[ ]");
         Unparser.this.pw.print('[');
         Unparser.this.unparseAtom(var1.index);
         Unparser.this.pw.print(']');
         return null;
      }

      @Nullable
      public Void visitFieldAccess(Java.FieldAccess var1) {
         Unparser.this.unparseLhs(var1.lhs, ".");
         Unparser.this.pw.print('.' + var1.field.getName());
         return null;
      }

      @Nullable
      public Void visitFieldAccessExpression(Java.FieldAccessExpression var1) {
         Unparser.this.unparseLhs(var1.lhs, ".");
         Unparser.this.pw.print('.' + var1.fieldName);
         return null;
      }

      @Nullable
      public Void visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) {
         if (var1.qualification != null) {
            Unparser.this.unparseType(var1.qualification);
            Unparser.this.pw.print(".super." + var1.fieldName);
         } else {
            Unparser.this.pw.print("super." + var1.fieldName);
         }

         return null;
      }

      @Nullable
      public Void visitLocalVariableAccess(Java.LocalVariableAccess var1) {
         Unparser.this.pw.print(var1.toString());
         return null;
      }

      @Nullable
      public Void visitParenthesizedExpression(Java.ParenthesizedExpression var1) {
         Unparser.this.pw.print('(');
         Unparser.this.unparseAtom(var1.value);
         Unparser.this.pw.print(')');
         return null;
      }
   };
   private final Visitor.ElementValueVisitor<Void, RuntimeException> elementValueUnparser = new Visitor.ElementValueVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitRvalue(Java.Rvalue var1) throws RuntimeException {
         var1.accept(Unparser.this.atomUnparser);
         return null;
      }

      @Nullable
      public Void visitAnnotation(Java.Annotation var1) {
         var1.accept(Unparser.this.annotationUnparser);
         return null;
      }

      @Nullable
      public Void visitElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) {
         if (var1.elementValues.length == 0) {
            Unparser.this.pw.append("{}");
            return null;
         }

         Unparser.this.pw.append("{ ");
         var1.elementValues[0].accept(this);

         for (int var2 = 1; var2 < var1.elementValues.length; var2++) {
            Unparser.this.pw.append(", ");
            var1.elementValues[var2].accept(this);
         }

         Unparser.this.pw.append(" }");
         return null;
      }
   };
   private final Visitor.AnnotationVisitor<Void, RuntimeException> annotationUnparser = new Visitor.AnnotationVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitMarkerAnnotation(Java.MarkerAnnotation var1) {
         Unparser.this.pw.append('@').append(var1.type.toString()).append(' ');
         return null;
      }

      @Nullable
      public Void visitNormalAnnotation(Java.NormalAnnotation var1) {
         Unparser.this.pw.append('@').append(var1.type.toString()).append('(');

         for (int var2 = 0; var2 < var1.elementValuePairs.length; var2++) {
            Java.ElementValuePair var3 = var1.elementValuePairs[var2];
            if (var2 > 0) {
               Unparser.this.pw.print(", ");
            }

            Unparser.this.pw.append(var3.identifier).append(" = ");
            var3.elementValue.accept(Unparser.this.elementValueUnparser);
         }

         Unparser.this.pw.append(") ");
         return null;
      }

      @Nullable
      public Void visitSingleElementAnnotation(Java.SingleElementAnnotation var1) {
         Unparser.this.pw.append('@').append(var1.type.toString()).append('(');
         var1.elementValue.accept(Unparser.this.elementValueUnparser);
         Unparser.this.pw.append(") ");
         return null;
      }
   };
   private final Visitor.ModifierVisitor<Void, RuntimeException> modifierUnparser = new Visitor.ModifierVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitAccessModifier(Java.AccessModifier var1) {
         Unparser.this.pw.print(var1.toString() + ' ');
         return null;
      }

      @Nullable
      public Void visitSingleElementAnnotation(Java.SingleElementAnnotation var1) {
         return var1.accept(Unparser.this.annotationUnparser);
      }

      @Nullable
      public Void visitNormalAnnotation(Java.NormalAnnotation var1) {
         return var1.accept(Unparser.this.annotationUnparser);
      }

      @Nullable
      public Void visitMarkerAnnotation(Java.MarkerAnnotation var1) {
         return var1.accept(Unparser.this.annotationUnparser);
      }
   };
   private final Visitor.LambdaParametersVisitor<Void, RuntimeException> lambdaParametersUnparser = new Visitor.LambdaParametersVisitor<Void, RuntimeException>(
      
   ) {
      @Nullable
      public Void visitIdentifierLambdaParameters(Java.IdentifierLambdaParameters var1) {
         Unparser.this.pw.print(var1.identifier);
         return null;
      }

      @Nullable
      public Void visitFormalLambdaParameters(Java.FormalLambdaParameters var1) {
         Unparser.this.unparseFormalParameters(var1.formalParameters);
         return null;
      }

      @Nullable
      public Void visitInferredLambdaParameters(Java.InferredLambdaParameters var1) {
         Unparser.this.pw.print(var1.names[0]);

         for (int var2 = 1; var2 < var1.names.length; var2++) {
            Unparser.this.pw.print(", " + var1.names[var2]);
         }

         return null;
      }
   };
   private final Visitor.LambdaBodyVisitor<Void, RuntimeException> lambdaBodyUnparser = new Visitor.LambdaBodyVisitor<Void, RuntimeException>() {
      @Nullable
      public Void visitBlockLambdaBody(Java.BlockLambdaBody var1) {
         Unparser.this.unparseBlock(var1.block);
         return null;
      }

      @Nullable
      public Void visitExpressionLambdaBody(Java.ExpressionLambdaBody var1) {
         Unparser.this.unparse(var1.expression, true);
         return null;
      }
   };
   private final Visitor.FunctionDeclaratorVisitor<Void, RuntimeException> functionDeclaratorUnparser = new Visitor.FunctionDeclaratorVisitor<Void, RuntimeException>(
      
   ) {
      @Nullable
      public Void visitConstructorDeclarator(Java.ConstructorDeclarator var1) {
         Unparser.this.unparseConstructorDeclarator(var1);
         return null;
      }

      @Nullable
      public Void visitMethodDeclarator(Java.MethodDeclarator var1) {
         Unparser.this.unparseMethodDeclarator(var1);
         return null;
      }
   };
   private final Visitor.TryStatementResourceVisitor<Void, RuntimeException> resourceUnparser = new Visitor.TryStatementResourceVisitor<Void, RuntimeException>(
      
   ) {
      @Nullable
      public Void visitLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1) {
         Unparser.this.unparseModifiers(var1.modifiers);
         Unparser.this.unparseType(var1.type);
         Unparser.this.pw.print(' ');
         Unparser.this.unparseVariableDeclarator(var1.variableDeclarator);
         return null;
      }

      @Nullable
      public Void visitVariableAccessResource(Java.TryStatement.VariableAccessResource var1) {
         Unparser.this.unparseAtom(var1.variableAccess);
         return null;
      }
   };
   protected final PrintWriter pw;
   private static final Set<String> LEFT_ASSOCIATIVE_OPERATORS = new HashSet<>();
   private static final Set<String> RIGHT_ASSOCIATIVE_OPERATORS = new HashSet<>();
   private static final Set<String> UNARY_OPERATORS = new HashSet<>();
   private static final Map<String, Integer> OPERATOR_PRECEDENCE = new HashMap<>();

   private void unparseInitializer(Java.Initializer var1) {
      this.unparseModifiers(var1.getModifiers());
      this.unparseBlockStatement(var1.block);
   }

   private void unparseFieldDeclaration(Java.FieldDeclaration var1) {
      this.unparseDocComment(var1);
      this.unparseModifiers(var1.modifiers);
      this.unparseType(var1.type);
      this.pw.print(' ');

      for (int var2 = 0; var2 < var1.variableDeclarators.length; var2++) {
         if (var2 > 0) {
            this.pw.print(", ");
         }

         this.unparseVariableDeclarator(var1.variableDeclarators[var2]);
      }

      this.pw.print(';');
   }

   private void unparseResources(Java.TryStatement.Resource[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var2 > 0) {
            this.pw.print("; ");
         }

         this.unparseResource(var1[var2]);
      }
   }

   public static void main(String[] var0) throws Exception {
      BufferedWriter var1 = new BufferedWriter(new OutputStreamWriter(System.out));

      for (String var5 : var0) {
         FileReader var6 = new FileReader(var5);

         Java.AbstractCompilationUnit var7;
         try {
            var7 = new Parser(new Scanner(var5, var6)).parseAbstractCompilationUnit();
         } finally {
            var6.close();
         }

         unparse(var7, var1);
      }

      var1.flush();
   }

   public static void unparse(Java.AbstractCompilationUnit var0, Writer var1) {
      Unparser var2 = new Unparser(var1);
      var2.unparseAbstractCompilationUnit(var0);
      var2.close();
   }

   public Unparser(Writer var1) {
      this.pw = new PrintWriter(new AutoIndentWriter(var1), true);
   }

   public void flush() {
      this.pw.flush();
   }

   @Override
   public void close() {
      this.pw.flush();
   }

   public void unparseAbstractCompilationUnit(Java.AbstractCompilationUnit var1) {
      var1.accept(this.compilationUnitUnparser);
   }

   public void unparseImportDeclaration(Java.AbstractCompilationUnit.ImportDeclaration var1) {
      var1.accept(this.importUnparser);
   }

   private void unparseConstructorDeclarator(Java.ConstructorDeclarator var1) {
      this.unparseDocComment(var1);
      this.unparseModifiers(var1.getModifiers());
      Java.AbstractClassDeclaration var2 = var1.getDeclaringClass();
      this.pw.print(var2 instanceof Java.NamedClassDeclaration ? ((Java.NamedClassDeclaration)var2).name : "UNNAMED");
      this.unparseFunctionDeclaratorRest(var1);
      List var3 = var1.statements;
      if (var3 == null) {
         this.pw.print(';');
      } else {
         this.pw.print(' ');
         Java.ConstructorInvocation var4 = var1.constructorInvocation;
         if (var4 != null) {
            this.pw.println('{');
            this.pw.print('�');
            this.unparseBlockStatement(var4);
            this.pw.println(';');
            if (!var3.isEmpty()) {
               this.pw.println();
               this.unparseStatements(var3);
            }

            this.pw.print("￼}");
         } else if (var3.isEmpty()) {
            this.pw.print("{}");
         } else {
            this.pw.println('{');
            this.pw.print('�');
            this.unparseStatements(var3);
            this.pw.print("￼}");
         }
      }
   }

   private void unparseMethodDeclarator(Java.MethodDeclarator var1) {
      List var2 = var1.statements;
      this.unparseDocComment(var1);
      this.unparseModifiers(var1.getModifiers());
      this.unparseTypeParameters(var1.getOptionalTypeParameters());
      this.unparseType(var1.type);
      this.pw.print(' ' + var1.name);
      this.unparseFunctionDeclaratorRest(var1);
      if (var2 == null) {
         this.pw.print(';');
      } else if (var2.isEmpty()) {
         this.pw.print(" {}");
      } else {
         this.pw.println(" {");
         this.pw.print('�');
         this.unparseStatements(var2);
         this.pw.print('￼');
         this.pw.print('}');
      }
   }

   public void unparseStatements(List<? extends Java.BlockStatement> var1) {
      int var2 = -1;

      for (Java.BlockStatement var4 : var1) {
         int var5 = var4 instanceof Java.Block
            ? 1
            : (
               var4 instanceof Java.LocalClassDeclarationStatement
                  ? 2
                  : (var4 instanceof Java.LocalVariableDeclarationStatement ? 3 : (var4 instanceof Java.SynchronizedStatement ? 4 : 99))
            );
         if (var2 != -1 && var2 != var5) {
            this.pw.println('\ufffe');
         }

         var2 = var5;
         this.unparseBlockStatement(var4);
         this.pw.println();
      }
   }

   private void unparseVariableDeclarator(Java.VariableDeclarator var1) {
      this.pw.print(var1.name);

      for (int var2 = 0; var2 < var1.brackets; var2++) {
         this.pw.print("[]");
      }

      Java.ArrayInitializerOrRvalue var3 = var1.initializer;
      if (var3 != null) {
         this.pw.print(" = ");
         this.unparseArrayInitializerOrRvalue(var3);
      }
   }

   private void unparseFormalParameter(Java.FunctionDeclarator.FormalParameter var1, boolean var2) {
      this.unparseModifiers(var1.modifiers);
      this.unparseType(var1.type);
      if (var2) {
         this.pw.write("...");
      }

      this.pw.print(" \uffff" + var1.name);
   }

   private void unparseCatchParameter(Java.CatchParameter var1) {
      if (var1.finaL) {
         this.pw.print("final ");
      }

      this.pw.write(var1.types[0].toString());

      for (int var2 = 1; var2 < var1.types.length; var2++) {
         this.pw.write(" | ");
         this.pw.write(var1.types[var2].toString());
      }

      this.pw.print(" \uffff" + var1.name);
   }

   public void unparseLambdaParameters(Java.LambdaParameters var1) {
      var1.accept(this.lambdaParametersUnparser);
   }

   public void unparseLambdaBody(Java.LambdaBody var1) {
      var1.accept(this.lambdaBodyUnparser);
   }

   public void unparseBlock(Java.Block var1) {
      if (var1.statements.isEmpty()) {
         this.pw.print("{}");
      } else {
         this.pw.println('{');
         this.pw.print('�');
         this.unparseStatements(var1.statements);
         this.pw.print("￼}");
      }
   }

   public void unparseBlockStatement(Java.BlockStatement var1) {
      var1.accept(this.blockStatementUnparser);
   }

   public void unparseTypeDeclaration(Java.TypeDeclaration var1) {
      var1.accept(this.typeDeclarationUnparser);
   }

   public void unparseType(Java.Type var1) {
      var1.accept(this.typeUnparser);
   }

   public void unparseAtom(Java.Atom var1) {
      var1.accept(this.atomUnparser);
   }

   private void unparseArrayInitializerOrRvalue(Java.ArrayInitializerOrRvalue var1) {
      var1.accept(this.arrayInitializerOrRvalueUnparser);
   }

   public void unparseRvalue(Java.Rvalue var1) {
      var1.accept(this.rvalueUnparser);
   }

   public void unparseLvalue(Java.Lvalue var1) {
      var1.accept(this.lvalueUnparser);
   }

   private void unparseUnaryOperation(Java.Rvalue var1, String var2) {
      int var3 = comparePrecedence(var2, var1);
      this.unparse(var1, var3 < 0);
   }

   private void unparseLhs(Java.Atom var1, String var2) {
      int var3 = comparePrecedence(var2, var1);
      this.unparse(var1, var3 < 0 || var3 == 0 && isLeftAssociate(var2));
   }

   private void unparseRhs(Java.Rvalue var1, String var2) {
      int var3 = comparePrecedence(var2, var1);
      this.unparse(var1, var3 < 0 || var3 == 0 && isRightAssociate(var2));
   }

   private void unparse(Java.Atom var1, boolean var2) {
      if (!var2) {
         this.pw.print("((( ");
      }

      this.unparseAtom(var1);
      if (!var2) {
         this.pw.print(" )))");
      }
   }

   private static boolean isRightAssociate(String var0) {
      return RIGHT_ASSOCIATIVE_OPERATORS.contains(var0);
   }

   private static boolean isLeftAssociate(String var0) {
      return LEFT_ASSOCIATIVE_OPERATORS.contains(var0);
   }

   private static int comparePrecedence(String var0, Java.Atom var1) {
      if (var1 instanceof Java.BinaryOperation) {
         return getOperatorPrecedence(var0) - getOperatorPrecedence(((Java.BinaryOperation)var1).operator);
      } else if (var1 instanceof Java.UnaryOperation) {
         return getOperatorPrecedence(var0) - getOperatorPrecedence(((Java.UnaryOperation)var1).operator + "x");
      } else if (var1 instanceof Java.ConditionalExpression) {
         return getOperatorPrecedence(var0) - getOperatorPrecedence("?:");
      } else if (var1 instanceof Java.Instanceof) {
         return getOperatorPrecedence(var0) - getOperatorPrecedence("instanceof");
      } else if (var1 instanceof Java.Cast) {
         return getOperatorPrecedence(var0) - getOperatorPrecedence("cast");
      } else if (var1 instanceof Java.MethodInvocation || var1 instanceof Java.FieldAccess) {
         return getOperatorPrecedence(var0) - getOperatorPrecedence(".");
      } else if (var1 instanceof Java.NewArray) {
         return getOperatorPrecedence(var0) - getOperatorPrecedence("new");
      } else if (var1 instanceof Java.Crement) {
         Java.Crement var2 = (Java.Crement)var1;
         return getOperatorPrecedence(var0) - getOperatorPrecedence(var2.pre ? var2.operator + "x" : "x" + var2.operator);
      } else {
         return -1;
      }
   }

   private static int getOperatorPrecedence(String var0) {
      return OPERATOR_PRECEDENCE.get(var0);
   }

   private void unparseNamedClassDeclaration(Java.NamedClassDeclaration var1) {
      this.unparseDocComment(var1);
      this.unparseModifiers(var1.getModifiers());
      this.pw.print("class " + var1.name);
      Java.Type var2 = var1.extendedType;
      if (var2 != null) {
         this.pw.print(" extends ");
         this.unparseType(var2);
      }

      if (var1.implementedTypes.length > 0) {
         this.pw.print(" implements " + Java.join(var1.implementedTypes, ", "));
      }

      this.pw.println(" {");
      this.pw.print('�');
      this.unparseClassDeclarationBody(var1);
      this.pw.print("￼}");
   }

   public void unparseClassDeclarationBody(Java.AbstractClassDeclaration var1) {
      for (Java.ConstructorDeclarator var3 : var1.constructors) {
         this.pw.println();
         var3.accept(this.typeBodyDeclarationUnparser);
         this.pw.println();
      }

      this.unparseTypeDeclarationBody(var1);

      for (Java.BlockStatement var5 : var1.fieldDeclarationsAndInitializers) {
         this.pw.println();
         var5.accept(this.blockStatementUnparser);
         this.pw.println();
      }
   }

   private static boolean classDeclarationBodyIsEmpty(Java.AbstractClassDeclaration var0) {
      return var0.constructors.isEmpty()
         && var0.getMethodDeclarations().isEmpty()
         && var0.getMemberTypeDeclarations().isEmpty()
         && var0.fieldDeclarationsAndInitializers.isEmpty();
   }

   private void unparseInterfaceDeclaration(Java.InterfaceDeclaration var1) {
      this.unparseDocComment(var1);
      this.unparseModifiers(var1.getModifiers());
      this.pw.print("interface ");
      this.pw.print(var1.name);
      if (var1.extendedTypes.length > 0) {
         this.pw.print(" extends " + Java.join(var1.extendedTypes, ", "));
      }

      this.pw.println(" {");
      this.pw.print('�');
      this.unparseTypeDeclarationBody(var1);

      for (Java.TypeBodyDeclaration var3 : var1.constantDeclarations) {
         var3.accept(this.typeBodyDeclarationUnparser);
         this.pw.println();
      }

      this.pw.print("￼}");
   }

   private void unparseTypeDeclarationBody(Java.TypeDeclaration var1) {
      for (Java.MethodDeclarator var3 : var1.getMethodDeclarations()) {
         this.pw.println();
         var3.accept(this.typeBodyDeclarationUnparser);
         this.pw.println();
      }

      for (Java.MemberTypeDeclaration var5 : var1.getMemberTypeDeclarations()) {
         this.pw.println();
         var5.accept(this.typeBodyDeclarationUnparser);
         this.pw.println();
      }
   }

   private void unparseFunctionDeclaratorRest(Java.FunctionDeclarator var1) {
      this.unparseFormalParameters(var1.formalParameters);
      if (var1.thrownExceptions.length > 0) {
         this.pw.print(" throws " + Java.join(var1.thrownExceptions, ", "));
      }
   }

   private void unparseFormalParameters(Java.FunctionDeclarator.FormalParameters var1) {
      boolean var2 = var1.parameters.length >= 4;
      this.pw.print('(');
      if (var2) {
         this.pw.println();
         this.pw.print('�');
      }

      for (int var3 = 0; var3 < var1.parameters.length; var3++) {
         if (var3 > 0) {
            if (var2) {
               this.pw.println(',');
            } else {
               this.pw.print(", ");
            }
         }

         this.unparseFormalParameter(var1.parameters[var3], var3 == var1.parameters.length - 1 && var1.variableArity);
      }

      if (var2) {
         this.pw.println();
         this.pw.print('￼');
      }

      this.pw.print(')');
   }

   private void unparseDocComment(Java.DocCommentable var1) {
      String var2 = var1.getDocComment();
      if (var2 != null) {
         this.pw.print("/**");
         BufferedReader var3 = new BufferedReader(new StringReader(var2));

         while (true) {
            String var4;
            try {
               var4 = var3.readLine();
            } catch (IOException var6) {
               throw new InternalCompilerException(null, var6);
            }

            if (var4 == null) {
               this.pw.println("/");
               break;
            }

            this.pw.println(var4);
            this.pw.print(" *");
         }
      }
   }

   private void unparseAnnotations(Java.Annotation[] var1) {
      for (Java.Annotation var5 : var1) {
         var5.accept(this.annotationUnparser);
      }
   }

   private void unparseModifiers(Java.Modifier[] var1) {
      for (Java.Modifier var5 : var1) {
         var5.accept(this.modifierUnparser);
      }
   }

   private void unparseTypeParameters(@Nullable Java.TypeParameter[] var1) {
      if (var1 != null) {
         this.pw.print('<');

         for (int var2 = 0; var2 < var1.length; var2++) {
            if (var2 > 0) {
               this.pw.print(", ");
            }

            this.unparseTypeParameter(var1[var2]);
         }

         this.pw.print("> ");
      }
   }

   private void unparseTypeParameter(Java.TypeParameter var1) {
      this.pw.print(var1.name);
      Java.ReferenceType[] var2 = var1.bound;
      if (var2 != null) {
         this.pw.print(" extends ");

         for (int var3 = 0; var3 < var2.length; var3++) {
            if (var3 > 0) {
               this.pw.print(", ");
            }

            this.unparseType(var2[var3]);
         }
      }
   }

   private void unparseFunctionInvocationArguments(Java.Rvalue[] var1) {
      boolean var2 = var1.length >= 5;
      this.pw.print('(');
      if (var2) {
         this.pw.println();
         this.pw.print('�');
      }

      for (int var3 = 0; var3 < var1.length; var3++) {
         if (var3 > 0) {
            if (var2) {
               this.pw.println(',');
            } else {
               this.pw.print(", ");
            }
         }

         this.unparseAtom(var1[var3]);
      }

      if (var2) {
         this.pw.println();
         this.pw.print('￼');
      }

      this.pw.print(')');
   }

   private void unparseEnumDeclaration(Java.EnumDeclaration var1) {
      this.unparseDocComment(var1);
      this.unparseModifiers(var1.getModifiers());
      this.pw.print("enum " + var1.getName());
      Java.Type[] var2 = var1.getImplementedTypes();
      if (var2.length > 0) {
         this.pw.print(" implements " + Java.join(var2, ", "));
      }

      this.pw.println(" {");
      this.pw.print('�');
      Iterator var3 = var1.getConstants().iterator();
      if (var3.hasNext()) {
         while (true) {
            this.typeDeclarationUnparser.visitEnumConstant((Java.EnumConstant)var3.next());
            if (!var3.hasNext()) {
               break;
            }

            this.pw.print(", ");
         }
      }

      this.pw.println();
      this.pw.println(';');
      this.unparseClassDeclarationBody((Java.AbstractClassDeclaration)var1);
      this.pw.print("￼}");
   }

   private void unparseAnnotationTypeDeclaration(Java.AnnotationTypeDeclaration var1) {
      this.unparseDocComment(var1);
      this.unparseModifiers(var1.getModifiers());
      this.pw.print("@interface ");
      this.pw.print(var1.getName());
      this.pw.println(" {");
      this.pw.print('�');
      this.unparseTypeDeclarationBody(var1);
      this.pw.print("￼}");
   }

   private void unparseFunctionDeclarator(Java.FunctionDeclarator var1) {
      var1.accept(this.functionDeclaratorUnparser);
   }

   private void unparseResource(Java.TryStatement.Resource var1) {
      var1.accept(this.resourceUnparser);
   }

   private void unparseVariableDeclarators(Java.VariableDeclarator[] var1) {
      this.unparseVariableDeclarator(var1[0]);

      for (int var2 = 1; var2 < var1.length; var2++) {
         this.pw.print(", ");
         this.unparseVariableDeclarator(var1[var2]);
      }
   }

   static {
      Object[] var0 = new Object[]{
         RIGHT_ASSOCIATIVE_OPERATORS,
         "=",
         "*=",
         "/=",
         "%=",
         "+=",
         "-=",
         "<<=",
         ">>=",
         ">>>=",
         "&=",
         "^=",
         "|=",
         RIGHT_ASSOCIATIVE_OPERATORS,
         "?:",
         LEFT_ASSOCIATIVE_OPERATORS,
         "||",
         LEFT_ASSOCIATIVE_OPERATORS,
         "&&",
         LEFT_ASSOCIATIVE_OPERATORS,
         "|",
         LEFT_ASSOCIATIVE_OPERATORS,
         "^",
         LEFT_ASSOCIATIVE_OPERATORS,
         "&",
         LEFT_ASSOCIATIVE_OPERATORS,
         "==",
         "!=",
         LEFT_ASSOCIATIVE_OPERATORS,
         "<",
         ">",
         "<=",
         ">=",
         "instanceof",
         LEFT_ASSOCIATIVE_OPERATORS,
         "<<",
         ">>",
         ">>>",
         LEFT_ASSOCIATIVE_OPERATORS,
         "+",
         "-",
         LEFT_ASSOCIATIVE_OPERATORS,
         "*",
         "/",
         "%",
         RIGHT_ASSOCIATIVE_OPERATORS,
         "cast",
         UNARY_OPERATORS,
         "++x",
         "--x",
         "+x",
         "-x",
         "~x",
         "!x",
         UNARY_OPERATORS,
         "x++",
         "x--",
         LEFT_ASSOCIATIVE_OPERATORS,
         "new",
         LEFT_ASSOCIATIVE_OPERATORS,
         ".",
         "[ ]"
      };
      int var1 = 0;
      int var2 = 0;

      label20:
      while (true) {
         Set var3 = (Set)var0[var2++];
         var1++;

         while (var2 != var0.length) {
            if (!(var0[var2] instanceof String)) {
               continue label20;
            }

            String var4 = (String)var0[var2++];
            var3.add(var4);
            OPERATOR_PRECEDENCE.put(var4, var1);
         }

         return;
      }
   }
}
