package org.codehaus.janino.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.Java;
import org.codehaus.janino.Visitor;

public class DeepCopier {
   private final Visitor.AbstractCompilationUnitVisitor<Java.AbstractCompilationUnit, CompileException> abstractCompilationUnitCopier = new Visitor.AbstractCompilationUnitVisitor<Java.AbstractCompilationUnit, CompileException>(
      
   ) {
      @Nullable
      public Java.AbstractCompilationUnit visitCompilationUnit(Java.CompilationUnit var1) throws CompileException {
         return DeepCopier.this.copyCompilationUnit(var1);
      }

      @Nullable
      public Java.AbstractCompilationUnit visitModularCompilationUnit(Java.ModularCompilationUnit var1) throws CompileException {
         return DeepCopier.this.copyModularCompilationUnit(var1);
      }
   };
   private final Visitor.ImportVisitor<Java.AbstractCompilationUnit.ImportDeclaration, CompileException> importCopier = new Visitor.ImportVisitor<Java.AbstractCompilationUnit.ImportDeclaration, CompileException>(
      
   ) {
      @Nullable
      public Java.AbstractCompilationUnit.ImportDeclaration visitSingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) throws CompileException {
         return DeepCopier.this.copySingleTypeImportDeclaration(var1);
      }

      @Nullable
      public Java.AbstractCompilationUnit.ImportDeclaration visitTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) throws CompileException {
         return DeepCopier.this.copyTypeImportOnDemandDeclaration(var1);
      }

      @Nullable
      public Java.AbstractCompilationUnit.ImportDeclaration visitSingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) throws CompileException {
         return DeepCopier.this.copySingleStaticImportDeclaration(var1);
      }

      @Nullable
      public Java.AbstractCompilationUnit.ImportDeclaration visitStaticImportOnDemandDeclaration(
         Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1
      ) throws CompileException {
         return DeepCopier.this.copyStaticImportOnDemandDeclaration(var1);
      }
   };
   private final Visitor.TypeDeclarationVisitor<Java.TypeDeclaration, CompileException> typeDeclarationCopier = new Visitor.TypeDeclarationVisitor<Java.TypeDeclaration, CompileException>(
      
   ) {
      @Nullable
      public Java.TypeDeclaration visitAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) throws CompileException {
         return DeepCopier.this.copyAnonymousClassDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitLocalClassDeclaration(Java.LocalClassDeclaration var1) throws CompileException {
         return DeepCopier.this.copyLocalClassDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitPackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) throws CompileException {
         return DeepCopier.this.copyPackageMemberClassDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitPackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) throws CompileException {
         return DeepCopier.this.copyPackageMemberInterfaceDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitEnumConstant(Java.EnumConstant var1) throws CompileException {
         return DeepCopier.this.copyEnumConstant(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitPackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) throws CompileException {
         return DeepCopier.this.copyPackageMemberEnumDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberAnnotationTypeDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitPackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) throws CompileException {
         return DeepCopier.this.copyPackageMemberAnnotationTypeDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberEnumDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberInterfaceDeclaration(var1);
      }

      @Nullable
      public Java.TypeDeclaration visitMemberClassDeclaration(Java.MemberClassDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberClassDeclaration(var1);
      }
   };
   private final Visitor.ArrayInitializerOrRvalueVisitor<Java.ArrayInitializerOrRvalue, CompileException> arrayInitializerOrRvalueCopier = new Visitor.ArrayInitializerOrRvalueVisitor<Java.ArrayInitializerOrRvalue, CompileException>(
      
   ) {
      public Java.ArrayInitializerOrRvalue visitArrayInitializer(Java.ArrayInitializer var1) throws CompileException {
         return DeepCopier.this.copyArrayInitializer(var1);
      }

      public Java.ArrayInitializerOrRvalue visitRvalue(Java.Rvalue var1) throws CompileException {
         return DeepCopier.this.copyRvalue(var1);
      }
   };
   private final Visitor.RvalueVisitor<Java.Rvalue, CompileException> rvalueCopier = new Visitor.RvalueVisitor<Java.Rvalue, CompileException>() {
      public Java.Rvalue visitLvalue(Java.Lvalue var1) throws CompileException {
         return DeepCopier.this.copyLvalue(var1);
      }

      public Java.Rvalue visitArrayLength(Java.ArrayLength var1) throws CompileException {
         return DeepCopier.this.copyArrayLength(var1);
      }

      public Java.Rvalue visitAssignment(Java.Assignment var1) throws CompileException {
         return DeepCopier.this.copyAssignment(var1);
      }

      public Java.Rvalue visitUnaryOperation(Java.UnaryOperation var1) throws CompileException {
         return DeepCopier.this.copyUnaryOperation(var1);
      }

      public Java.Rvalue visitBinaryOperation(Java.BinaryOperation var1) throws CompileException {
         return DeepCopier.this.copyBinaryOperation(var1);
      }

      public Java.Rvalue visitCast(Java.Cast var1) throws CompileException {
         return DeepCopier.this.copyCast(var1);
      }

      public Java.Rvalue visitClassLiteral(Java.ClassLiteral var1) throws CompileException {
         return DeepCopier.this.copyClassLiteral(var1);
      }

      public Java.Rvalue visitConditionalExpression(Java.ConditionalExpression var1) throws CompileException {
         return DeepCopier.this.copyConditionalExpression(var1);
      }

      public Java.Rvalue visitCrement(Java.Crement var1) throws CompileException {
         return DeepCopier.this.copyCrement(var1);
      }

      public Java.Rvalue visitInstanceof(Java.Instanceof var1) throws CompileException {
         return DeepCopier.this.copyInstanceof(var1);
      }

      public Java.Rvalue visitMethodInvocation(Java.MethodInvocation var1) throws CompileException {
         return DeepCopier.this.copyMethodInvocation(var1);
      }

      public Java.Rvalue visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws CompileException {
         return DeepCopier.this.copySuperclassMethodInvocation(var1);
      }

      public Java.Rvalue visitIntegerLiteral(Java.IntegerLiteral var1) throws CompileException {
         return DeepCopier.this.copyIntegerLiteral(var1);
      }

      public Java.Rvalue visitFloatingPointLiteral(Java.FloatingPointLiteral var1) throws CompileException {
         return DeepCopier.this.copyFloatingPointLiteral(var1);
      }

      public Java.Rvalue visitBooleanLiteral(Java.BooleanLiteral var1) throws CompileException {
         return DeepCopier.this.copyBooleanLiteral(var1);
      }

      public Java.Rvalue visitCharacterLiteral(Java.CharacterLiteral var1) throws CompileException {
         return DeepCopier.this.copyCharacterLiteral(var1);
      }

      public Java.Rvalue visitStringLiteral(Java.StringLiteral var1) throws CompileException {
         return DeepCopier.this.copyStringLiteral(var1);
      }

      public Java.Rvalue visitTextBlock(Java.TextBlock var1) throws CompileException {
         return DeepCopier.this.copyTextBlock(var1);
      }

      public Java.Rvalue visitNullLiteral(Java.NullLiteral var1) throws CompileException {
         return DeepCopier.this.copyNullLiteral(var1);
      }

      public Java.Rvalue visitSimpleConstant(Java.SimpleConstant var1) throws CompileException {
         return DeepCopier.this.copySimpleLiteral(var1);
      }

      public Java.Rvalue visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws CompileException {
         return DeepCopier.this.copyNewAnonymousClassInstance(var1);
      }

      public Java.Rvalue visitNewArray(Java.NewArray var1) throws CompileException {
         return DeepCopier.this.copyNewArray(var1);
      }

      public Java.Rvalue visitNewInitializedArray(Java.NewInitializedArray var1) throws CompileException {
         return DeepCopier.this.copyNewInitializedArray(var1);
      }

      public Java.Rvalue visitNewClassInstance(Java.NewClassInstance var1) throws CompileException {
         return DeepCopier.this.copyNewClassInstance(var1);
      }

      public Java.Rvalue visitParameterAccess(Java.ParameterAccess var1) throws CompileException {
         return DeepCopier.this.copyParameterAccess(var1);
      }

      public Java.Rvalue visitQualifiedThisReference(Java.QualifiedThisReference var1) throws CompileException {
         return DeepCopier.this.copyQualifiedThisReference(var1);
      }

      public Java.Rvalue visitThisReference(Java.ThisReference var1) throws CompileException {
         return DeepCopier.this.copyThisReference(var1);
      }

      public Java.Rvalue visitLambdaExpression(Java.LambdaExpression var1) throws CompileException {
         return DeepCopier.this.copyLambdaExpression(var1);
      }

      public Java.Rvalue visitMethodReference(Java.MethodReference var1) throws CompileException {
         return DeepCopier.this.copyMethodReference(var1);
      }

      public Java.Rvalue visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws CompileException {
         return DeepCopier.this.copyClassInstanceCreationReference(var1);
      }

      public Java.Rvalue visitArrayCreationReference(Java.ArrayCreationReference var1) throws CompileException {
         return DeepCopier.this.copyArrayCreationReference(var1);
      }
   };
   private final Visitor.LvalueVisitor<Java.Lvalue, CompileException> lvalueCopier = new Visitor.LvalueVisitor<Java.Lvalue, CompileException>() {
      @Nullable
      public Java.Lvalue visitAmbiguousName(Java.AmbiguousName var1) throws CompileException {
         return DeepCopier.this.copyAmbiguousName(var1);
      }

      @Nullable
      public Java.Lvalue visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
         return DeepCopier.this.copyArrayAccessExpression(var1);
      }

      @Nullable
      public Java.Lvalue visitFieldAccess(Java.FieldAccess var1) throws CompileException {
         return DeepCopier.this.copyFieldAccess(var1);
      }

      @Nullable
      public Java.Lvalue visitFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
         return DeepCopier.this.copyFieldAccessExpression(var1);
      }

      @Nullable
      public Java.Lvalue visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
         return DeepCopier.this.copySuperclassFieldAccessExpression(var1);
      }

      @Nullable
      public Java.Lvalue visitLocalVariableAccess(Java.LocalVariableAccess var1) throws CompileException {
         return DeepCopier.this.copyLocalVariableAccess(var1);
      }

      @Nullable
      public Java.Lvalue visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
         return DeepCopier.this.copyParenthesizedExpression(var1);
      }
   };
   private final Visitor.TypeBodyDeclarationVisitor<Java.TypeBodyDeclaration, CompileException> typeBodyDeclarationCopier = new Visitor.TypeBodyDeclarationVisitor<Java.TypeBodyDeclaration, CompileException>(
      
   ) {
      public Java.TypeBodyDeclaration visitFunctionDeclarator(Java.FunctionDeclarator var1) throws CompileException {
         return DeepCopier.this.copyFunctionDeclarator(var1);
      }

      public Java.TypeBodyDeclaration visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberAnnotationTypeDeclaration(var1);
      }

      public Java.TypeBodyDeclaration visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberInterfaceDeclaration(var1);
      }

      public Java.TypeBodyDeclaration visitMemberClassDeclaration(Java.MemberClassDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberClassDeclaration(var1);
      }

      public Java.TypeBodyDeclaration visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws CompileException {
         return DeepCopier.this.copyMemberEnumDeclaration(var1);
      }

      public Java.TypeBodyDeclaration visitInitializer(Java.Initializer var1) throws CompileException {
         return DeepCopier.this.copyInitializer(var1);
      }

      public Java.TypeBodyDeclaration visitFieldDeclaration(Java.FieldDeclaration var1) throws CompileException {
         return DeepCopier.this.copyFieldDeclaration(var1);
      }
   };
   private final Visitor.FunctionDeclaratorVisitor<Java.FunctionDeclarator, CompileException> functionDeclaratorCopier = new Visitor.FunctionDeclaratorVisitor<Java.FunctionDeclarator, CompileException>(
      
   ) {
      public Java.FunctionDeclarator visitConstructorDeclarator(Java.ConstructorDeclarator var1) throws CompileException {
         return DeepCopier.this.copyConstructorDeclarator(var1);
      }

      public Java.FunctionDeclarator visitMethodDeclarator(Java.MethodDeclarator var1) throws CompileException {
         return DeepCopier.this.copyMethodDeclarator(var1);
      }
   };
   private final Visitor.BlockStatementVisitor<Java.BlockStatement, CompileException> blockStatementCopier = new Visitor.BlockStatementVisitor<Java.BlockStatement, CompileException>(
      
   ) {
      public Java.BlockStatement visitInitializer(Java.Initializer var1) throws CompileException {
         return DeepCopier.this.copyInitializer(var1);
      }

      public Java.BlockStatement visitFieldDeclaration(Java.FieldDeclaration var1) throws CompileException {
         return DeepCopier.this.copyFieldDeclaration(var1);
      }

      public Java.BlockStatement visitLabeledStatement(Java.LabeledStatement var1) throws CompileException {
         return DeepCopier.this.copyLabeledStatement(var1);
      }

      public Java.BlockStatement visitBlock(Java.Block var1) throws CompileException {
         return DeepCopier.this.copyBlock(var1);
      }

      public Java.BlockStatement visitExpressionStatement(Java.ExpressionStatement var1) throws CompileException {
         return DeepCopier.this.copyExpressionStatement(var1);
      }

      public Java.BlockStatement visitIfStatement(Java.IfStatement var1) throws CompileException {
         return DeepCopier.this.copyIfStatement(var1);
      }

      public Java.BlockStatement visitForStatement(Java.ForStatement var1) throws CompileException {
         return DeepCopier.this.copyForStatement(var1);
      }

      public Java.BlockStatement visitForEachStatement(Java.ForEachStatement var1) throws CompileException {
         return DeepCopier.this.copyForEachStatement(var1);
      }

      public Java.BlockStatement visitWhileStatement(Java.WhileStatement var1) throws CompileException {
         return DeepCopier.this.copyWhileStatement(var1);
      }

      public Java.BlockStatement visitTryStatement(Java.TryStatement var1) throws CompileException {
         return DeepCopier.this.copyTryStatement(var1);
      }

      public Java.BlockStatement visitSwitchStatement(Java.SwitchStatement var1) throws CompileException {
         return DeepCopier.this.copySwitchStatement(var1);
      }

      public Java.BlockStatement visitSynchronizedStatement(Java.SynchronizedStatement var1) throws CompileException {
         return DeepCopier.this.copySynchronizedStatement(var1);
      }

      public Java.BlockStatement visitDoStatement(Java.DoStatement var1) throws CompileException {
         return DeepCopier.this.copyDoStatement(var1);
      }

      public Java.BlockStatement visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws CompileException {
         return DeepCopier.this.copyLocalVariableDeclarationStatement(var1);
      }

      public Java.BlockStatement visitReturnStatement(Java.ReturnStatement var1) throws CompileException {
         return DeepCopier.this.copyReturnStatement(var1);
      }

      public Java.BlockStatement visitThrowStatement(Java.ThrowStatement var1) throws CompileException {
         return DeepCopier.this.copyThrowStatement(var1);
      }

      public Java.BlockStatement visitBreakStatement(Java.BreakStatement var1) throws CompileException {
         return DeepCopier.this.copyBreakStatement(var1);
      }

      public Java.BlockStatement visitContinueStatement(Java.ContinueStatement var1) throws CompileException {
         return DeepCopier.this.copyContinueStatement(var1);
      }

      public Java.BlockStatement visitAssertStatement(Java.AssertStatement var1) throws CompileException {
         return DeepCopier.this.copyAssertStatement(var1);
      }

      public Java.BlockStatement visitEmptyStatement(Java.EmptyStatement var1) throws CompileException {
         return DeepCopier.this.copyEmptyStatement(var1);
      }

      public Java.BlockStatement visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) throws CompileException {
         return DeepCopier.this.copyLocalClassDeclarationStatement(var1);
      }

      public Java.BlockStatement visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws CompileException {
         return DeepCopier.this.copyAlternateConstructorInvocation(var1);
      }

      public Java.BlockStatement visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws CompileException {
         return DeepCopier.this.copySuperConstructorInvocation(var1);
      }
   };
   private final Visitor.FieldDeclarationOrInitializerVisitor<Java.FieldDeclarationOrInitializer, CompileException> fieldDeclarationOrInitializerCopier = new Visitor.FieldDeclarationOrInitializerVisitor<Java.FieldDeclarationOrInitializer, CompileException>(
      
   ) {
      public Java.FieldDeclarationOrInitializer visitInitializer(Java.Initializer var1) throws CompileException {
         return DeepCopier.this.copyInitializer(var1);
      }

      public Java.FieldDeclarationOrInitializer visitFieldDeclaration(Java.FieldDeclaration var1) throws CompileException {
         return DeepCopier.this.copyFieldDeclaration(var1);
      }
   };
   private final Visitor.TypeVisitor<Java.Type, CompileException> typeCopier = new Visitor.TypeVisitor<Java.Type, CompileException>() {
      public Java.Type visitArrayType(Java.ArrayType var1) throws CompileException {
         return DeepCopier.this.copyArrayType(var1);
      }

      public Java.Type visitPrimitiveType(Java.PrimitiveType var1) throws CompileException {
         return DeepCopier.this.copyPrimitiveType(var1);
      }

      public Java.Type visitReferenceType(Java.ReferenceType var1) throws CompileException {
         return DeepCopier.this.copyReferenceType(var1);
      }

      public Java.Type visitRvalueMemberType(Java.RvalueMemberType var1) throws CompileException {
         return DeepCopier.this.copyRvalueMemberType(var1);
      }

      public Java.Type visitSimpleType(Java.SimpleType var1) throws CompileException {
         return DeepCopier.this.copySimpleType(var1);
      }
   };
   private final Visitor.AtomVisitor<Java.Atom, CompileException> atomCopier = new Visitor.AtomVisitor<Java.Atom, CompileException>() {
      public Java.Atom visitRvalue(Java.Rvalue var1) throws CompileException {
         return DeepCopier.this.copyRvalue(var1);
      }

      public Java.Atom visitPackage(Java.Package var1) throws CompileException {
         return DeepCopier.this.copyPackage(var1);
      }

      public Java.Atom visitType(Java.Type var1) throws CompileException {
         return DeepCopier.this.copyType(var1);
      }

      public Java.Atom visitConstructorInvocation(Java.ConstructorInvocation var1) throws CompileException {
         return DeepCopier.this.copyConstructorInvocation(var1);
      }
   };
   private final Visitor.ConstructorInvocationVisitor<Java.ConstructorInvocation, CompileException> constructorInvocationCopier = new Visitor.ConstructorInvocationVisitor<Java.ConstructorInvocation, CompileException>(
      
   ) {
      public Java.ConstructorInvocation visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws CompileException {
         return DeepCopier.this.copyAlternateConstructorInvocation(var1);
      }

      public Java.ConstructorInvocation visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws CompileException {
         return DeepCopier.this.copySuperConstructorInvocation(var1);
      }
   };
   private final Visitor.ElementValueVisitor<Java.ElementValue, CompileException> elementValueCopier = new Visitor.ElementValueVisitor<Java.ElementValue, CompileException>(
      
   ) {
      public Java.ElementValue visitRvalue(Java.Rvalue var1) throws CompileException {
         return DeepCopier.this.copyRvalue(var1);
      }

      public Java.ElementValue visitElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws CompileException {
         return DeepCopier.this.copyElementValueArrayInitializer(var1);
      }

      public Java.ElementValue visitAnnotation(Java.Annotation var1) throws CompileException {
         return DeepCopier.this.copyAnnotation(var1);
      }
   };
   private final Visitor.AnnotationVisitor<Java.Annotation, CompileException> annotationCopier = new Visitor.AnnotationVisitor<Java.Annotation, CompileException>(
      
   ) {
      public Java.Annotation visitMarkerAnnotation(Java.MarkerAnnotation var1) throws CompileException {
         return DeepCopier.this.copyMarkerAnnotation(var1);
      }

      public Java.Annotation visitNormalAnnotation(Java.NormalAnnotation var1) throws CompileException {
         return DeepCopier.this.copyNormalAnnotation(var1);
      }

      public Java.Annotation visitSingleElementAnnotation(Java.SingleElementAnnotation var1) throws CompileException {
         return DeepCopier.this.copySingleElementAnnotation(var1);
      }
   };
   private final Visitor.ModifierVisitor<Java.Modifier, CompileException> modifierCopier = new Visitor.ModifierVisitor<Java.Modifier, CompileException>() {
      @Nullable
      public Java.Modifier visitMarkerAnnotation(Java.MarkerAnnotation var1) throws CompileException {
         return DeepCopier.this.copyMarkerAnnotation(var1);
      }

      @Nullable
      public Java.Modifier visitNormalAnnotation(Java.NormalAnnotation var1) throws CompileException {
         return DeepCopier.this.copyNormalAnnotation(var1);
      }

      @Nullable
      public Java.Modifier visitSingleElementAnnotation(Java.SingleElementAnnotation var1) throws CompileException {
         return DeepCopier.this.copySingleElementAnnotation(var1);
      }

      @Nullable
      public Java.Modifier visitAccessModifier(Java.AccessModifier var1) throws CompileException {
         return DeepCopier.this.copyAccessModifier(var1);
      }
   };
   private final Visitor.TryStatementResourceVisitor<Java.TryStatement.Resource, CompileException> resourceCopier = new Visitor.TryStatementResourceVisitor<Java.TryStatement.Resource, CompileException>(
      
   ) {
      public Java.TryStatement.Resource visitLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1) throws CompileException {
         return DeepCopier.this.copyLocalVariableDeclaratorResource(var1);
      }

      public Java.TryStatement.Resource visitVariableAccessResource(Java.TryStatement.VariableAccessResource var1) throws CompileException {
         return DeepCopier.this.copyVariableAccessResource(var1);
      }
   };
   private final Visitor.TypeArgumentVisitor<Java.TypeArgument, CompileException> typeArgumentCopier = new Visitor.TypeArgumentVisitor<Java.TypeArgument, CompileException>(
      
   ) {
      @Nullable
      public Java.TypeArgument visitWildcard(Java.Wildcard var1) throws CompileException {
         return DeepCopier.this.copyWildcard(var1);
      }

      @Nullable
      public Java.TypeArgument visitReferenceType(Java.ReferenceType var1) throws CompileException {
         return DeepCopier.this.copyReferenceType(var1);
      }

      @Nullable
      public Java.TypeArgument visitArrayType(Java.ArrayType var1) throws CompileException {
         return DeepCopier.this.copyArrayType(var1);
      }
   };

   public Java.AbstractCompilationUnit copyAbstractCompilationUnit(Java.AbstractCompilationUnit var1) throws CompileException {
      return assertNotNull(var1.accept(this.abstractCompilationUnitCopier));
   }

   public Java.AbstractCompilationUnit.ImportDeclaration copyImportDeclaration(Java.AbstractCompilationUnit.ImportDeclaration var1) throws CompileException {
      return assertNotNull(var1.accept(this.importCopier));
   }

   public Java.TypeDeclaration copyTypeDeclaration(Java.TypeDeclaration var1) throws CompileException {
      return assertNotNull(var1.accept(this.typeDeclarationCopier));
   }

   public Java.TypeBodyDeclaration copyTypeBodyDeclaration(Java.TypeBodyDeclaration var1) throws CompileException {
      return assertNotNull(var1.accept(this.typeBodyDeclarationCopier));
   }

   public Java.FunctionDeclarator copyFunctionDeclarator(Java.FunctionDeclarator var1) throws CompileException {
      return assertNotNull(var1.accept(this.functionDeclaratorCopier));
   }

   public Java.BlockStatement copyBlockStatement(Java.BlockStatement var1) throws CompileException {
      return assertNotNull(var1.accept(this.blockStatementCopier));
   }

   public Java.FieldDeclarationOrInitializer copyFieldDeclarationOrInitializer(Java.FieldDeclarationOrInitializer var1) throws CompileException {
      return assertNotNull(var1.accept(this.fieldDeclarationOrInitializerCopier));
   }

   public Java.TryStatement.Resource copyResource(Java.TryStatement.Resource var1) throws CompileException {
      return assertNotNull(var1.accept(this.resourceCopier));
   }

   public Java.TypeArgument copyTypeArgument(Java.TypeArgument var1) throws CompileException {
      return assertNotNull(var1.accept(this.typeArgumentCopier));
   }

   public Java.ConstructorInvocation copyConstructorInvocation(Java.ConstructorInvocation var1) throws CompileException {
      return assertNotNull(var1.accept(this.constructorInvocationCopier));
   }

   public Java.ElementValue copyElementValue(Java.ElementValue var1) throws CompileException {
      return assertNotNull(var1.accept(this.elementValueCopier));
   }

   public Java.Annotation copyAnnotation(Java.Annotation var1) throws CompileException {
      return assertNotNull(var1.accept(this.annotationCopier));
   }

   public Java.Rvalue copyRvalue(Java.Rvalue var1) throws CompileException {
      return assertNotNull(var1.accept(this.rvalueCopier));
   }

   public Java.Lvalue copyLvalue(Java.Lvalue var1) throws CompileException {
      return assertNotNull(var1.accept(this.lvalueCopier));
   }

   public Java.Type copyType(Java.Type var1) throws CompileException {
      return assertNotNull(var1.accept(this.typeCopier));
   }

   public Java.Atom copyAtom(Java.Atom var1) throws CompileException {
      return assertNotNull(var1.accept(this.atomCopier));
   }

   public Java.ArrayInitializerOrRvalue copyArrayInitializerOrRvalue(Java.ArrayInitializerOrRvalue var1) throws CompileException {
      return assertNotNull(var1.accept(this.arrayInitializerOrRvalueCopier));
   }

   public Java.PackageMemberTypeDeclaration copyPackageMemberTypeDeclaration(Java.PackageMemberTypeDeclaration var1) throws CompileException {
      return (Java.PackageMemberTypeDeclaration)this.copyTypeDeclaration(var1);
   }

   public Java.MemberTypeDeclaration copyMemberTypeDeclaration(Java.MemberTypeDeclaration var1) throws CompileException {
      return (Java.MemberTypeDeclaration)this.copyTypeDeclaration(var1);
   }

   public Java.Statement copyStatement(Java.Statement var1) throws CompileException {
      return (Java.Statement)this.copyBlockStatement(var1);
   }

   @Nullable
   public Java.PackageDeclaration copyOptionalPackageDeclaration(@Nullable Java.PackageDeclaration var1) throws CompileException {
      return var1 == null ? null : this.copyPackageDeclaration(var1);
   }

   @Nullable
   public Java.BlockStatement copyOptionalBlockStatement(@Nullable Java.BlockStatement var1) throws CompileException {
      return var1 == null ? null : this.copyBlockStatement(var1);
   }

   @Nullable
   public Java.Block copyOptionalBlock(@Nullable Java.Block var1) throws CompileException {
      return var1 == null ? null : this.copyBlock(var1);
   }

   @Nullable
   public Java.ArrayInitializer copyOptionalArrayInitializer(@Nullable Java.ArrayInitializer var1) throws CompileException {
      return var1 == null ? null : this.copyArrayInitializer(var1);
   }

   @Nullable
   public Java.ArrayType copyOptionalArrayType(@Nullable Java.ArrayType var1) throws CompileException {
      return var1 == null ? null : this.copyArrayType(var1);
   }

   @Nullable
   public Java.ReferenceType copyOptionalReferenceType(@Nullable Java.ReferenceType var1) throws CompileException {
      return var1 == null ? null : this.copyReferenceType(var1);
   }

   @Nullable
   public Java.ConstructorInvocation copyOptionalConstructorInvocation(@Nullable Java.ConstructorInvocation var1) throws CompileException {
      return var1 == null ? null : this.copyConstructorInvocation(var1);
   }

   @Nullable
   public Java.ElementValue copyOptionalElementValue(@Nullable Java.ElementValue var1) throws CompileException {
      return var1 == null ? null : this.copyElementValue(var1);
   }

   @Nullable
   public Java.Rvalue copyOptionalRvalue(@Nullable Java.Rvalue var1) throws CompileException {
      return var1 == null ? null : this.copyRvalue(var1);
   }

   @Nullable
   public Java.Type copyOptionalType(@Nullable Java.Type var1) throws CompileException {
      return var1 == null ? null : this.copyType(var1);
   }

   @Nullable
   public Java.Atom copyOptionalAtom(@Nullable Java.Atom var1) throws CompileException {
      return var1 == null ? null : this.copyAtom(var1);
   }

   @Nullable
   public Java.ArrayInitializerOrRvalue copyOptionalArrayInitializerOrRvalue(@Nullable Java.ArrayInitializerOrRvalue var1) throws CompileException {
      return var1 == null ? null : this.copyArrayInitializerOrRvalue(var1);
   }

   @Nullable
   public Java.ReferenceType[] copyOptionalReferenceTypes(@Nullable Java.ReferenceType[] var1) throws CompileException {
      return var1 == null ? null : this.copyReferenceTypes(var1);
   }

   @Nullable
   public Java.TypeArgument[] copyOptionalTypeArguments(@Nullable Java.TypeArgument[] var1) throws CompileException {
      return var1 == null ? null : this.copyTypeArguments(var1);
   }

   @Nullable
   public Java.Rvalue[] copyOptionalRvalues(@Nullable Java.Rvalue[] var1) throws CompileException {
      return var1 == null ? null : this.copyRvalues(var1);
   }

   @Nullable
   public Java.TypeParameter[] copyOptionalTypeParameters(@Nullable Java.TypeParameter[] var1) throws CompileException {
      return var1 == null ? null : this.copyTypeParameters(var1);
   }

   @Nullable
   public List<Java.BlockStatement> copyOptionalStatements(@Nullable Collection<? extends Java.BlockStatement> var1) throws CompileException {
      return var1 == null ? null : this.copyStatements(var1);
   }

   public Java.AbstractCompilationUnit.ImportDeclaration[] copyImportDeclarations(Java.AbstractCompilationUnit.ImportDeclaration[] var1) throws CompileException {
      Java.AbstractCompilationUnit.ImportDeclaration[] var2 = new Java.AbstractCompilationUnit.ImportDeclaration[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyImportDeclaration(var1[var3]);
      }

      return var2;
   }

   public Java.TypeArgument[] copyTypeArguments(Java.TypeArgument[] var1) throws CompileException {
      Java.TypeArgument[] var2 = new Java.TypeArgument[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyTypeArgument(var1[var3]);
      }

      return var2;
   }

   public Java.VariableDeclarator[] copyVariableDeclarators(Java.VariableDeclarator[] var1) throws CompileException {
      Java.VariableDeclarator[] var2 = new Java.VariableDeclarator[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyVariableDeclarator(var1[var3]);
      }

      return var2;
   }

   public Java.ArrayInitializerOrRvalue[] copyArrayInitializerOrRvalues(Java.ArrayInitializerOrRvalue[] var1) throws CompileException {
      Java.ArrayInitializerOrRvalue[] var2 = new Java.ArrayInitializerOrRvalue[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyOptionalArrayInitializerOrRvalue(var1[var3]);
      }

      return var2;
   }

   public Java.ReferenceType[] copyReferenceTypes(Java.ReferenceType[] var1) throws CompileException {
      Java.ReferenceType[] var2 = new Java.ReferenceType[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyReferenceType(var1[var3]);
      }

      return var2;
   }

   public Java.ElementValue[] copyElementValues(Java.ElementValue[] var1) throws CompileException {
      Java.ElementValue[] var2 = new Java.ElementValue[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyOptionalElementValue(var1[var3]);
      }

      return var2;
   }

   public Java.ElementValuePair[] copyElementValuePairs(Java.ElementValuePair[] var1) throws CompileException {
      Java.ElementValuePair[] var2 = new Java.ElementValuePair[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyElementValuePair(var1[var3]);
      }

      return var2;
   }

   public Java.Type[] copyTypes(Java.Type[] var1) throws CompileException {
      Java.Type[] var2 = new Java.Type[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyType(var1[var3]);
      }

      return var2;
   }

   public Java.TypeParameter[] copyTypeParameters(Java.TypeParameter[] var1) throws CompileException {
      Java.TypeParameter[] var2 = new Java.TypeParameter[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyTypeParameter(var1[var3]);
      }

      return var2;
   }

   public Java.FunctionDeclarator.FormalParameter[] copyFormalParameters(Java.FunctionDeclarator.FormalParameter[] var1) throws CompileException {
      Java.FunctionDeclarator.FormalParameter[] var2 = new Java.FunctionDeclarator.FormalParameter[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.copyFormalParameter(var1[var3]);
      }

      return var2;
   }

   public Java.Annotation[] copyAnnotations(Java.Annotation[] var1) throws CompileException {
      Java.Annotation[] var2 = new Java.Annotation[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = this.copyAnnotation(var1[var3]);
      }

      return var2;
   }

   public Java.Rvalue[] copyRvalues(Java.Rvalue[] var1) throws CompileException {
      return this.copyRvalues(Arrays.asList(var1)).toArray(new Java.Rvalue[0]);
   }

   public List<Java.BlockStatement> copyBlockStatements(Collection<? extends Java.BlockStatement> var1) throws CompileException {
      ArrayList var2 = new ArrayList(var1.size());

      for (Java.BlockStatement var4 : var1) {
         var2.add(this.copyBlockStatement(var4));
      }

      return var2;
   }

   public List<Java.TryStatement.Resource> copyResources(Collection<? extends Java.TryStatement.Resource> var1) throws CompileException {
      ArrayList var2 = new ArrayList(var1.size());

      for (Java.TryStatement.Resource var4 : var1) {
         var2.add(this.copyResource(var4));
      }

      return var2;
   }

   public List<Java.CatchClause> copyCatchClauses(Collection<? extends Java.CatchClause> var1) throws CompileException {
      ArrayList var2 = new ArrayList(var1.size());

      for (Java.CatchClause var4 : var1) {
         var2.add(this.copyCatchClause(var4));
      }

      return var2;
   }

   public List<Java.SwitchStatement.SwitchBlockStatementGroup> copySwitchBlockStatementGroups(
      Collection<? extends Java.SwitchStatement.SwitchBlockStatementGroup> var1
   ) throws CompileException {
      ArrayList var2 = new ArrayList(var1.size());

      for (Java.SwitchStatement.SwitchBlockStatementGroup var4 : var1) {
         var2.add(this.copySwitchBlockStatementGroup(var4));
      }

      return var2;
   }

   public List<Java.BlockStatement> copyStatements(Collection<? extends Java.BlockStatement> var1) throws CompileException {
      ArrayList var2 = new ArrayList(var1.size());

      for (Java.BlockStatement var4 : var1) {
         var2.add(this.copyBlockStatement(var4));
      }

      return var2;
   }

   public List<Java.Rvalue> copyRvalues(Collection<? extends Java.Rvalue> var1) throws CompileException {
      ArrayList var2 = new ArrayList(var1.size());

      for (Java.Rvalue var4 : var1) {
         var2.add(this.copyRvalue(var4));
      }

      return var2;
   }

   public Java.CompilationUnit copyCompilationUnit(Java.CompilationUnit var1) throws CompileException {
      Java.CompilationUnit var2 = new Java.CompilationUnit(var1.fileName, this.copyImportDeclarations(var1.importDeclarations));
      var2.setPackageDeclaration(this.copyOptionalPackageDeclaration(var1.packageDeclaration));

      for (Java.PackageMemberTypeDeclaration var4 : var1.packageMemberTypeDeclarations) {
         var2.addPackageMemberTypeDeclaration(this.copyPackageMemberTypeDeclaration(var4));
      }

      return var2;
   }

   public Java.ModularCompilationUnit copyModularCompilationUnit(Java.ModularCompilationUnit var1) throws CompileException {
      return new Java.ModularCompilationUnit(var1.fileName, this.copyImportDeclarations(var1.importDeclarations), var1.moduleDeclaration);
   }

   public Java.TypeArgument copyWildcard(Java.Wildcard var1) throws CompileException {
      return new Java.Wildcard(var1.bounds, this.copyOptionalReferenceType(var1.referenceType));
   }

   public Java.PackageDeclaration copyPackageDeclaration(Java.PackageDeclaration var1) throws CompileException {
      return new Java.PackageDeclaration(var1.getLocation(), var1.packageName);
   }

   public Java.AbstractCompilationUnit.ImportDeclaration copySingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) throws CompileException {
      return new Java.AbstractCompilationUnit.SingleTypeImportDeclaration(var1.getLocation(), (String[])var1.identifiers.clone());
   }

   public Java.AbstractCompilationUnit.ImportDeclaration copyTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) throws CompileException {
      return new Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration(var1.getLocation(), (String[])var1.identifiers.clone());
   }

   public Java.AbstractCompilationUnit.ImportDeclaration copySingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) throws CompileException {
      return new Java.AbstractCompilationUnit.SingleStaticImportDeclaration(var1.getLocation(), (String[])var1.identifiers.clone());
   }

   public Java.AbstractCompilationUnit.ImportDeclaration copyStaticImportOnDemandDeclaration(Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1) throws CompileException {
      return new Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration(var1.getLocation(), (String[])var1.identifiers.clone());
   }

   public Java.AnonymousClassDeclaration copyAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) throws CompileException {
      Java.AnonymousClassDeclaration var2 = new Java.AnonymousClassDeclaration(var1.getLocation(), this.copyType(var1.baseType));

      for (Java.FieldDeclarationOrInitializer var4 : var1.fieldDeclarationsAndInitializers) {
         var2.addFieldDeclarationOrInitializer(this.copyFieldDeclarationOrInitializer(var4));
      }

      for (Java.ConstructorDeclarator var8 : var1.constructors) {
         var2.addConstructor(this.copyConstructorDeclarator(var8));
      }

      for (Java.MethodDeclarator var9 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var9));
      }

      for (Java.MemberTypeDeclaration var10 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var10));
      }

      return var2;
   }

   public Java.LocalClassDeclaration copyLocalClassDeclaration(Java.LocalClassDeclaration var1) throws CompileException {
      Java.LocalClassDeclaration var2 = new Java.LocalClassDeclaration(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.getModifiers()),
         var1.name,
         var1.getOptionalTypeParameters(),
         var1.extendedType,
         this.copyTypes(var1.implementedTypes)
      );

      for (Java.FieldDeclarationOrInitializer var4 : var1.fieldDeclarationsAndInitializers) {
         var2.addFieldDeclarationOrInitializer(this.copyFieldDeclarationOrInitializer(var4));
      }

      for (Java.ConstructorDeclarator var8 : var1.constructors) {
         var2.addConstructor(this.copyConstructorDeclarator(var8));
      }

      for (Java.MethodDeclarator var9 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var9));
      }

      for (Java.MemberTypeDeclaration var10 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var10));
      }

      return var2;
   }

   public Java.TypeDeclaration copyPackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) throws CompileException {
      Java.PackageMemberClassDeclaration var2 = new Java.PackageMemberClassDeclaration(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.getModifiers()),
         var1.name,
         this.copyOptionalTypeParameters(var1.getOptionalTypeParameters()),
         this.copyOptionalType(var1.extendedType),
         this.copyTypes(var1.implementedTypes)
      );

      for (Java.FieldDeclarationOrInitializer var4 : var1.fieldDeclarationsAndInitializers) {
         var2.addFieldDeclarationOrInitializer(this.copyFieldDeclarationOrInitializer(var4));
      }

      for (Java.ConstructorDeclarator var8 : var1.constructors) {
         var2.addConstructor(this.copyConstructorDeclarator(var8));
      }

      for (Java.MethodDeclarator var9 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var9));
      }

      for (Java.MemberTypeDeclaration var10 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var10));
      }

      return var2;
   }

   public Java.MemberTypeDeclaration copyMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws CompileException {
      Java.MemberInterfaceDeclaration var2 = new Java.MemberInterfaceDeclaration(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.getModifiers()),
         var1.name,
         this.copyOptionalTypeParameters(var1.getOptionalTypeParameters()),
         this.copyTypes(var1.extendedTypes)
      );

      for (Java.MethodDeclarator var4 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var4));
      }

      for (Java.MemberTypeDeclaration var6 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var6));
      }

      return var2;
   }

   public Java.TypeDeclaration copyPackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) throws CompileException {
      Java.PackageMemberInterfaceDeclaration var2 = new Java.PackageMemberInterfaceDeclaration(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.getModifiers()),
         var1.name,
         this.copyOptionalTypeParameters(var1.getOptionalTypeParameters()),
         this.copyTypes(var1.extendedTypes)
      );

      for (Java.MethodDeclarator var4 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var4));
      }

      for (Java.MemberTypeDeclaration var7 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var7));
      }

      for (Java.FieldDeclaration var8 : var1.constantDeclarations) {
         var2.addConstantDeclaration(this.copyFieldDeclaration(var8));
      }

      return var2;
   }

   public Java.MemberTypeDeclaration copyMemberClassDeclaration(Java.MemberClassDeclaration var1) throws CompileException {
      Java.MemberClassDeclaration var2 = new Java.MemberClassDeclaration(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.getModifiers()),
         var1.name,
         this.copyOptionalTypeParameters(var1.getOptionalTypeParameters()),
         this.copyOptionalType(var1.extendedType),
         this.copyTypes(var1.implementedTypes)
      );

      for (Java.FieldDeclarationOrInitializer var4 : var1.fieldDeclarationsAndInitializers) {
         var2.addFieldDeclarationOrInitializer(this.copyFieldDeclarationOrInitializer(var4));
      }

      for (Java.ConstructorDeclarator var8 : var1.constructors) {
         var2.addConstructor(this.copyConstructorDeclarator(var8));
      }

      for (Java.MethodDeclarator var9 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var9));
      }

      for (Java.MemberTypeDeclaration var10 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var10));
      }

      return var2;
   }

   public Java.ConstructorDeclarator copyConstructorDeclarator(Java.ConstructorDeclarator var1) throws CompileException {
      return new Java.ConstructorDeclarator(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.getModifiers()),
         this.copyFormalParameters(var1.formalParameters),
         this.copyTypes(var1.thrownExceptions),
         this.copyOptionalConstructorInvocation(var1.constructorInvocation),
         this.copyBlockStatements(assertNotNull(var1.statements))
      );
   }

   public Java.Initializer copyInitializer(Java.Initializer var1) throws CompileException {
      return new Java.Initializer(var1.getLocation(), this.copyModifiers(var1.modifiers), this.copyBlock(var1.block));
   }

   public Java.MethodDeclarator copyMethodDeclarator(Java.MethodDeclarator var1) throws CompileException {
      return new Java.MethodDeclarator(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.getModifiers()),
         this.copyOptionalTypeParameters(var1.typeParameters),
         this.copyType(var1.type),
         var1.name,
         this.copyFormalParameters(var1.formalParameters),
         this.copyTypes(var1.thrownExceptions),
         this.copyOptionalElementValue(var1.defaultValue),
         this.copyOptionalStatements(var1.statements)
      );
   }

   public Java.FieldDeclaration copyFieldDeclaration(Java.FieldDeclaration var1) throws CompileException {
      return new Java.FieldDeclaration(
         var1.getLocation(),
         var1.getDocComment(),
         this.copyModifiers(var1.modifiers),
         this.copyType(var1.type),
         this.copyVariableDeclarators(var1.variableDeclarators)
      );
   }

   public Java.VariableDeclarator copyVariableDeclarator(Java.VariableDeclarator var1) throws CompileException {
      return new Java.VariableDeclarator(var1.getLocation(), var1.name, var1.brackets, this.copyOptionalArrayInitializerOrRvalue(var1.initializer));
   }

   public Java.BlockStatement copyLabeledStatement(Java.LabeledStatement var1) throws CompileException {
      return new Java.LabeledStatement(var1.getLocation(), var1.label, this.copyStatement(var1.body));
   }

   public Java.Block copyBlock(Java.Block var1) throws CompileException {
      Java.Block var2 = new Java.Block(var1.getLocation());

      for (Java.BlockStatement var4 : var1.statements) {
         var2.addStatement(this.copyBlockStatement(var4));
      }

      return var2;
   }

   public Java.BlockStatement copyExpressionStatement(Java.ExpressionStatement var1) throws CompileException {
      return new Java.ExpressionStatement(this.copyRvalue(var1.rvalue));
   }

   public Java.BlockStatement copyIfStatement(Java.IfStatement var1) throws CompileException {
      return new Java.IfStatement(
         var1.getLocation(), this.copyRvalue(var1.condition), this.copyBlockStatement(var1.thenStatement), this.copyOptionalBlockStatement(var1.elseStatement)
      );
   }

   public Java.BlockStatement copyForStatement(Java.ForStatement var1) throws CompileException {
      return new Java.ForStatement(
         var1.getLocation(),
         this.copyOptionalBlockStatement(var1.init),
         this.copyOptionalRvalue(var1.condition),
         this.copyOptionalRvalues(var1.update),
         this.copyBlockStatement(var1.body)
      );
   }

   public Java.BlockStatement copyForEachStatement(Java.ForEachStatement var1) throws CompileException {
      return new Java.ForEachStatement(
         var1.getLocation(), this.copyFormalParameter(var1.currentElement), this.copyRvalue(var1.expression), this.copyBlockStatement(var1.body)
      );
   }

   public Java.BlockStatement copyWhileStatement(Java.WhileStatement var1) throws CompileException {
      return new Java.WhileStatement(var1.getLocation(), this.copyRvalue(var1.condition), this.copyBlockStatement(var1.body));
   }

   public Java.BlockStatement copyTryStatement(Java.TryStatement var1) throws CompileException {
      return new Java.TryStatement(
         var1.getLocation(),
         this.copyResources(var1.resources),
         this.copyBlockStatement(var1.body),
         this.copyCatchClauses(var1.catchClauses),
         this.copyOptionalBlock(var1.finallY)
      );
   }

   public Java.CatchClause copyCatchClause(Java.CatchClause var1) throws CompileException {
      return new Java.CatchClause(var1.getLocation(), this.copyCatchParameter(var1.catchParameter), this.copyBlockStatement(var1.body));
   }

   public Java.BlockStatement copySwitchStatement(Java.SwitchStatement var1) throws CompileException {
      return new Java.SwitchStatement(var1.getLocation(), this.copyRvalue(var1.condition), this.copySwitchBlockStatementGroups(var1.sbsgs));
   }

   public Java.SwitchStatement.SwitchBlockStatementGroup copySwitchBlockStatementGroup(Java.SwitchStatement.SwitchBlockStatementGroup var1) throws CompileException {
      return new Java.SwitchStatement.SwitchBlockStatementGroup(
         var1.getLocation(), this.copyRvalues(var1.caseLabels), var1.hasDefaultLabel, this.copyBlockStatements(var1.blockStatements)
      );
   }

   public Java.BlockStatement copySynchronizedStatement(Java.SynchronizedStatement var1) throws CompileException {
      return new Java.SynchronizedStatement(var1.getLocation(), this.copyRvalue(var1.expression), this.copyBlockStatement(var1.body));
   }

   public Java.BlockStatement copyDoStatement(Java.DoStatement var1) throws CompileException {
      return new Java.DoStatement(var1.getLocation(), this.copyBlockStatement(var1.body), this.copyRvalue(var1.condition));
   }

   public Java.BlockStatement copyLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws CompileException {
      return new Java.LocalVariableDeclarationStatement(
         var1.getLocation(), this.copyModifiers(var1.modifiers), this.copyType(var1.type), this.copyVariableDeclarators(var1.variableDeclarators)
      );
   }

   public Java.BlockStatement copyReturnStatement(Java.ReturnStatement var1) throws CompileException {
      return new Java.ReturnStatement(var1.getLocation(), this.copyOptionalRvalue(var1.returnValue));
   }

   public Java.BlockStatement copyThrowStatement(Java.ThrowStatement var1) throws CompileException {
      return new Java.ThrowStatement(var1.getLocation(), this.copyRvalue(var1.expression));
   }

   public Java.BlockStatement copyBreakStatement(Java.BreakStatement var1) throws CompileException {
      return new Java.BreakStatement(var1.getLocation(), var1.label);
   }

   public Java.BlockStatement copyContinueStatement(Java.ContinueStatement var1) throws CompileException {
      return new Java.ContinueStatement(var1.getLocation(), var1.label);
   }

   public Java.BlockStatement copyAssertStatement(Java.AssertStatement var1) throws CompileException {
      return new Java.AssertStatement(var1.getLocation(), this.copyRvalue(var1.expression1), this.copyOptionalRvalue(var1.expression2));
   }

   public Java.BlockStatement copyEmptyStatement(Java.EmptyStatement var1) throws CompileException {
      return new Java.EmptyStatement(var1.getLocation());
   }

   public Java.BlockStatement copyLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) throws CompileException {
      return new Java.LocalClassDeclarationStatement(this.copyLocalClassDeclaration(var1.lcd));
   }

   public Java.Atom copyPackage(Java.Package var1) throws CompileException {
      return new Java.Package(var1.getLocation(), var1.name);
   }

   public Java.Rvalue copyArrayLength(Java.ArrayLength var1) throws CompileException {
      return new Java.ArrayLength(var1.getLocation(), this.copyRvalue(var1.lhs));
   }

   public Java.Rvalue copyAssignment(Java.Assignment var1) throws CompileException {
      return new Java.Assignment(var1.getLocation(), this.copyLvalue(var1.lhs), var1.operator, this.copyRvalue(var1.rhs));
   }

   public Java.Rvalue copyUnaryOperation(Java.UnaryOperation var1) throws CompileException {
      return new Java.UnaryOperation(var1.getLocation(), var1.operator, this.copyRvalue(var1.operand));
   }

   public Java.Rvalue copyBinaryOperation(Java.BinaryOperation var1) throws CompileException {
      return new Java.BinaryOperation(var1.getLocation(), this.copyRvalue(var1.lhs), var1.operator, this.copyRvalue(var1.rhs));
   }

   public Java.Rvalue copyCast(Java.Cast var1) throws CompileException {
      return new Java.Cast(var1.getLocation(), this.copyType(var1.targetType), this.copyRvalue(var1.value));
   }

   public Java.Rvalue copyClassLiteral(Java.ClassLiteral var1) throws CompileException {
      return new Java.ClassLiteral(var1.getLocation(), this.copyType(var1.type));
   }

   public Java.Rvalue copyConditionalExpression(Java.ConditionalExpression var1) throws CompileException {
      return new Java.ConditionalExpression(var1.getLocation(), this.copyRvalue(var1.lhs), this.copyRvalue(var1.mhs), this.copyRvalue(var1.rhs));
   }

   public Java.Rvalue copyCrement(Java.Crement var1) throws CompileException {
      return var1.pre
         ? new Java.Crement(var1.getLocation(), var1.operator, this.copyLvalue(var1.operand))
         : new Java.Crement(var1.getLocation(), this.copyLvalue(var1.operand), var1.operator);
   }

   public Java.Rvalue copyInstanceof(Java.Instanceof var1) throws CompileException {
      return new Java.Instanceof(var1.getLocation(), this.copyRvalue(var1.lhs), this.copyType(var1.rhs));
   }

   public Java.Rvalue copyMethodInvocation(Java.MethodInvocation var1) throws CompileException {
      return new Java.MethodInvocation(var1.getLocation(), this.copyOptionalAtom(var1.target), var1.methodName, this.copyRvalues(var1.arguments));
   }

   public Java.Rvalue copySuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws CompileException {
      return new Java.SuperclassMethodInvocation(var1.getLocation(), var1.methodName, this.copyRvalues(var1.arguments));
   }

   public Java.Rvalue copyIntegerLiteral(Java.IntegerLiteral var1) throws CompileException {
      return new Java.IntegerLiteral(var1.getLocation(), var1.value);
   }

   public Java.Rvalue copyFloatingPointLiteral(Java.FloatingPointLiteral var1) throws CompileException {
      return new Java.FloatingPointLiteral(var1.getLocation(), var1.value);
   }

   public Java.Rvalue copyBooleanLiteral(Java.BooleanLiteral var1) throws CompileException {
      return new Java.BooleanLiteral(var1.getLocation(), var1.value);
   }

   public Java.Rvalue copyCharacterLiteral(Java.CharacterLiteral var1) throws CompileException {
      return new Java.CharacterLiteral(var1.getLocation(), var1.value);
   }

   public Java.Rvalue copyStringLiteral(Java.StringLiteral var1) throws CompileException {
      return new Java.StringLiteral(var1.getLocation(), var1.value);
   }

   public Java.Rvalue copyTextBlock(Java.TextBlock var1) throws CompileException {
      return new Java.TextBlock(var1.getLocation(), var1.value);
   }

   public Java.Rvalue copyNullLiteral(Java.NullLiteral var1) throws CompileException {
      return new Java.NullLiteral(var1.getLocation());
   }

   public Java.Rvalue copySimpleLiteral(Java.SimpleConstant var1) throws CompileException {
      throw new AssertionError();
   }

   public Java.Rvalue copyNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws CompileException {
      return new Java.NewAnonymousClassInstance(
         var1.getLocation(),
         this.copyOptionalRvalue(var1.qualification),
         this.copyAnonymousClassDeclaration(var1.anonymousClassDeclaration),
         this.copyRvalues(var1.arguments)
      );
   }

   public Java.Rvalue copyNewArray(Java.NewArray var1) throws CompileException {
      return new Java.NewArray(var1.getLocation(), this.copyType(var1.type), this.copyRvalues(var1.dimExprs), var1.dims);
   }

   public Java.Rvalue copyNewInitializedArray(Java.NewInitializedArray var1) throws CompileException {
      return new Java.NewInitializedArray(var1.getLocation(), this.copyOptionalArrayType(var1.arrayType), this.copyArrayInitializer(var1.arrayInitializer));
   }

   public Java.ArrayInitializer copyArrayInitializer(Java.ArrayInitializer var1) throws CompileException {
      return new Java.ArrayInitializer(var1.getLocation(), this.copyArrayInitializerOrRvalues(var1.values));
   }

   public Java.Rvalue copyNewClassInstance(Java.NewClassInstance var1) throws CompileException {
      return var1.type != null
         ? new Java.NewClassInstance(
            var1.getLocation(), this.copyOptionalRvalue(var1.qualification), this.copyType(assertNotNull(var1.type)), this.copyRvalues(var1.arguments)
         )
         : new Java.NewClassInstance(
            var1.getLocation(), this.copyOptionalRvalue(var1.qualification), assertNotNull(var1.iType), this.copyRvalues(var1.arguments)
         );
   }

   public Java.Rvalue copyParameterAccess(Java.ParameterAccess var1) throws CompileException {
      return this.copyRvalue(var1);
   }

   public Java.Rvalue copyQualifiedThisReference(Java.QualifiedThisReference var1) throws CompileException {
      return new Java.QualifiedThisReference(var1.getLocation(), this.copyType(var1.qualification));
   }

   public Java.Rvalue copyThisReference(Java.ThisReference var1) throws CompileException {
      return new Java.ThisReference(var1.getLocation());
   }

   public Java.Rvalue copyLambdaExpression(Java.LambdaExpression var1) {
      return new Java.LambdaExpression(var1.getLocation(), var1.parameters, var1.body);
   }

   public Java.Rvalue copyArrayCreationReference(Java.ArrayCreationReference var1) throws CompileException {
      return new Java.ArrayCreationReference(var1.getLocation(), this.copyArrayType(var1.type));
   }

   public Java.Rvalue copyClassInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws CompileException {
      return new Java.ClassInstanceCreationReference(var1.getLocation(), this.copyType(var1.type), this.copyOptionalTypeArguments(var1.typeArguments));
   }

   public Java.Rvalue copyMethodReference(Java.MethodReference var1) throws CompileException {
      return new Java.MethodReference(var1.getLocation(), this.copyAtom(var1.lhs), var1.methodName);
   }

   public Java.ArrayType copyArrayType(Java.ArrayType var1) throws CompileException {
      return new Java.ArrayType(this.copyType(var1.componentType));
   }

   public Java.Type copyPrimitiveType(Java.PrimitiveType var1) throws CompileException {
      return new Java.PrimitiveType(var1.getLocation(), var1.primitive);
   }

   public Java.ReferenceType copyReferenceType(Java.ReferenceType var1) throws CompileException {
      return new Java.ReferenceType(
         var1.getLocation(), this.copyAnnotations(var1.annotations), var1.identifiers, this.copyOptionalTypeArguments(var1.typeArguments)
      );
   }

   public Java.Type copyRvalueMemberType(Java.RvalueMemberType var1) throws CompileException {
      return new Java.RvalueMemberType(var1.getLocation(), this.copyRvalue(var1.rvalue), var1.identifier);
   }

   public Java.Type copySimpleType(Java.SimpleType var1) throws CompileException {
      return new Java.SimpleType(var1.getLocation(), var1.iType);
   }

   public Java.ConstructorInvocation copyAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws CompileException {
      return new Java.AlternateConstructorInvocation(var1.getLocation(), this.copyRvalues(var1.arguments));
   }

   public Java.ConstructorInvocation copySuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws CompileException {
      return new Java.SuperConstructorInvocation(var1.getLocation(), this.copyOptionalRvalue(var1.qualification), this.copyRvalues(var1.arguments));
   }

   public Java.Lvalue copyAmbiguousName(Java.AmbiguousName var1) throws CompileException {
      return new Java.AmbiguousName(var1.getLocation(), Arrays.copyOf(var1.identifiers, var1.n));
   }

   public Java.Lvalue copyArrayAccessExpression(Java.ArrayAccessExpression var1) throws CompileException {
      return new Java.ArrayAccessExpression(var1.getLocation(), this.copyRvalue(var1.lhs), this.copyRvalue(var1.index));
   }

   public Java.Lvalue copyFieldAccess(Java.FieldAccess var1) throws CompileException {
      return new Java.FieldAccess(var1.getLocation(), this.copyAtom(var1.lhs), var1.field);
   }

   public Java.Lvalue copyFieldAccessExpression(Java.FieldAccessExpression var1) throws CompileException {
      return new Java.FieldAccessExpression(var1.getLocation(), this.copyAtom(var1.lhs), var1.fieldName);
   }

   public Java.Lvalue copySuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws CompileException {
      return new Java.SuperclassFieldAccessExpression(var1.getLocation(), this.copyOptionalType(var1.qualification), var1.fieldName);
   }

   public Java.Lvalue copyLocalVariableAccess(Java.LocalVariableAccess var1) throws CompileException {
      throw new AssertionError();
   }

   public Java.Lvalue copyParenthesizedExpression(Java.ParenthesizedExpression var1) throws CompileException {
      return new Java.ParenthesizedExpression(var1.getLocation(), this.copyRvalue(var1.value));
   }

   public Java.ElementValue copyElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws CompileException {
      return new Java.ElementValueArrayInitializer(this.copyElementValues(var1.elementValues), var1.getLocation());
   }

   public Java.Annotation copySingleElementAnnotation(Java.SingleElementAnnotation var1) throws CompileException {
      return new Java.SingleElementAnnotation(this.copyReferenceType((Java.ReferenceType)var1.type), this.copyElementValue(var1.elementValue));
   }

   public Java.Annotation copyNormalAnnotation(Java.NormalAnnotation var1) throws CompileException {
      return new Java.NormalAnnotation(this.copyReferenceType((Java.ReferenceType)var1.type), this.copyElementValuePairs(var1.elementValuePairs));
   }

   public Java.ElementValuePair copyElementValuePair(Java.ElementValuePair var1) throws CompileException {
      return new Java.ElementValuePair(var1.identifier, this.copyElementValue(var1.elementValue));
   }

   public Java.Annotation copyMarkerAnnotation(Java.MarkerAnnotation var1) throws CompileException {
      return new Java.MarkerAnnotation(this.copyType(var1.type));
   }

   public Java.FunctionDeclarator.FormalParameters copyFormalParameters(Java.FunctionDeclarator.FormalParameters var1) throws CompileException {
      return new Java.FunctionDeclarator.FormalParameters(var1.getLocation(), this.copyFormalParameters(var1.parameters), var1.variableArity);
   }

   public Java.FunctionDeclarator.FormalParameter copyFormalParameter(Java.FunctionDeclarator.FormalParameter var1) throws CompileException {
      return new Java.FunctionDeclarator.FormalParameter(var1.getLocation(), this.copyModifiers(var1.modifiers), this.copyType(var1.type), var1.name);
   }

   public Java.CatchParameter copyCatchParameter(Java.CatchParameter var1) throws CompileException {
      return new Java.CatchParameter(var1.getLocation(), var1.finaL, this.copyTypes(var1.types), var1.name);
   }

   public Java.EnumConstant copyEnumConstant(Java.EnumConstant var1) throws CompileException {
      Java.EnumConstant var2 = new Java.EnumConstant(
         var1.getLocation(), var1.docComment, this.copyModifiers(var1.getModifiers()), var1.name, this.copyOptionalRvalues(var1.arguments)
      );

      for (Java.FieldDeclarationOrInitializer var4 : var1.fieldDeclarationsAndInitializers) {
         var2.addFieldDeclarationOrInitializer(this.copyFieldDeclarationOrInitializer(var4));
      }

      return var2;
   }

   public Java.TypeDeclaration copyPackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) throws CompileException {
      Java.PackageMemberEnumDeclaration var2 = new Java.PackageMemberEnumDeclaration(
         var1.getLocation(), var1.getDocComment(), this.copyModifiers(var1.getModifiers()), var1.name, this.copyTypes(var1.implementedTypes)
      );

      for (Java.EnumConstant var4 : var1.getConstants()) {
         var2.addConstant(this.copyEnumConstant(var4));
      }

      for (Java.ConstructorDeclarator var9 : var1.constructors) {
         var2.addConstructor(this.copyConstructorDeclarator(var9));
      }

      for (Java.MethodDeclarator var10 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var10));
      }

      for (Java.MemberTypeDeclaration var11 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var11));
      }

      for (Java.FieldDeclarationOrInitializer var12 : var1.fieldDeclarationsAndInitializers) {
         var2.addFieldDeclarationOrInitializer(this.copyFieldDeclarationOrInitializer(var12));
      }

      return var2;
   }

   public Java.MemberTypeDeclaration copyMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws CompileException {
      Java.MemberEnumDeclaration var2 = new Java.MemberEnumDeclaration(
         var1.getLocation(), var1.getDocComment(), this.copyModifiers(var1.getModifiers()), var1.name, this.copyTypes(var1.implementedTypes)
      );

      for (Java.EnumConstant var4 : var1.getConstants()) {
         var2.addConstant(this.copyEnumConstant(var4));
      }

      for (Java.ConstructorDeclarator var9 : var1.constructors) {
         var2.addConstructor(this.copyConstructorDeclarator(var9));
      }

      for (Java.MethodDeclarator var10 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var10));
      }

      for (Java.MemberTypeDeclaration var11 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var11));
      }

      for (Java.FieldDeclarationOrInitializer var12 : var1.fieldDeclarationsAndInitializers) {
         var2.addFieldDeclarationOrInitializer(this.copyFieldDeclarationOrInitializer(var12));
      }

      return var2;
   }

   public Java.TypeDeclaration copyPackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) throws CompileException {
      Java.PackageMemberAnnotationTypeDeclaration var2 = new Java.PackageMemberAnnotationTypeDeclaration(
         var1.getLocation(), var1.getDocComment(), this.copyModifiers(var1.getModifiers()), var1.name
      );

      for (Java.FieldDeclaration var4 : var1.constantDeclarations) {
         var2.addConstantDeclaration(this.copyFieldDeclaration(var4));
      }

      return var2;
   }

   public Java.MemberTypeDeclaration copyMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws CompileException {
      Java.MemberAnnotationTypeDeclaration var2 = new Java.MemberAnnotationTypeDeclaration(
         var1.getLocation(), var1.getDocComment(), this.copyModifiers(var1.getModifiers()), var1.name
      );

      for (Java.FieldDeclaration var4 : var1.constantDeclarations) {
         var2.addConstantDeclaration(this.copyFieldDeclaration(var4));
      }

      for (Java.MethodDeclarator var7 : var1.getMethodDeclarations()) {
         var2.addDeclaredMethod(this.copyMethodDeclarator(var7));
      }

      for (Java.MemberTypeDeclaration var8 : var1.getMemberTypeDeclarations()) {
         var2.addMemberTypeDeclaration(this.copyMemberTypeDeclaration(var8));
      }

      return var2;
   }

   public Java.TryStatement.Resource copyLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1) throws CompileException {
      return new Java.TryStatement.LocalVariableDeclaratorResource(
         var1.getLocation(), this.copyModifiers(var1.modifiers), this.copyType(var1.type), this.copyVariableDeclarator(var1.variableDeclarator)
      );
   }

   public Java.TryStatement.Resource copyVariableAccessResource(Java.TryStatement.VariableAccessResource var1) throws CompileException {
      return new Java.TryStatement.VariableAccessResource(var1.getLocation(), this.copyRvalue(var1.variableAccess));
   }

   public Java.Modifier[] copyModifiers(Java.Modifier[] var1) throws CompileException {
      Java.Modifier[] var2 = new Java.Modifier[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = this.copyModifier(var1[var3]);
      }

      return var2;
   }

   public Java.Modifier copyModifier(Java.Modifier var1) throws CompileException {
      return assertNotNull(var1.accept(this.modifierCopier));
   }

   public Java.AccessModifier copyAccessModifier(Java.AccessModifier var1) {
      return new Java.AccessModifier(var1.keyword, var1.getLocation());
   }

   public Java.TypeParameter copyTypeParameter(Java.TypeParameter var1) throws CompileException {
      return new Java.TypeParameter(var1.name, this.copyOptionalReferenceTypes(var1.bound));
   }

   private static <T> T assertNotNull(@Nullable T var0) {
      assert var0 != null;
      return (T)var0;
   }
}
