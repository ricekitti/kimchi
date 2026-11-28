package org.codehaus.janino;

import org.codehaus.commons.nullanalysis.Nullable;

public final class Visitor {
   private Visitor() {
   }

   public interface AbstractCompilationUnitVisitor<R, EX extends Throwable> {
      @Nullable
      R visitCompilationUnit(Java.CompilationUnit var1) throws EX;

      @Nullable
      R visitModularCompilationUnit(Java.ModularCompilationUnit var1) throws EX;
   }

   public interface AnnotationVisitor<R, EX extends Throwable> {
      @Nullable
      R visitMarkerAnnotation(Java.MarkerAnnotation var1) throws EX;

      @Nullable
      R visitNormalAnnotation(Java.NormalAnnotation var1) throws EX;

      @Nullable
      R visitSingleElementAnnotation(Java.SingleElementAnnotation var1) throws EX;
   }

   public interface ArrayInitializerOrRvalueVisitor<R, EX extends Throwable> {
      @Nullable
      R visitArrayInitializer(Java.ArrayInitializer var1) throws EX;

      @Nullable
      R visitRvalue(Java.Rvalue var1) throws EX;
   }

   public interface AtomVisitor<R, EX extends Throwable> {
      @Nullable
      R visitPackage(Java.Package var1) throws EX;

      @Nullable
      R visitRvalue(Java.Rvalue var1) throws EX;

      @Nullable
      R visitType(Java.Type var1) throws EX;

      @Nullable
      R visitConstructorInvocation(Java.ConstructorInvocation var1) throws EX;
   }

   public interface BlockStatementVisitor<R, EX extends Throwable> extends Visitor.FieldDeclarationOrInitializerVisitor<R, EX> {
      @Nullable
      R visitLabeledStatement(Java.LabeledStatement var1) throws EX;

      @Nullable
      R visitBlock(Java.Block var1) throws EX;

      @Nullable
      R visitExpressionStatement(Java.ExpressionStatement var1) throws EX;

      @Nullable
      R visitIfStatement(Java.IfStatement var1) throws EX;

      @Nullable
      R visitForStatement(Java.ForStatement var1) throws EX;

      @Nullable
      R visitForEachStatement(Java.ForEachStatement var1) throws EX;

      @Nullable
      R visitWhileStatement(Java.WhileStatement var1) throws EX;

      @Nullable
      R visitTryStatement(Java.TryStatement var1) throws EX;

      @Nullable
      R visitSwitchStatement(Java.SwitchStatement var1) throws EX;

      @Nullable
      R visitSynchronizedStatement(Java.SynchronizedStatement var1) throws EX;

      @Nullable
      R visitDoStatement(Java.DoStatement var1) throws EX;

      @Nullable
      R visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws EX;

      @Nullable
      R visitReturnStatement(Java.ReturnStatement var1) throws EX;

      @Nullable
      R visitThrowStatement(Java.ThrowStatement var1) throws EX;

      @Nullable
      R visitBreakStatement(Java.BreakStatement var1) throws EX;

      @Nullable
      R visitContinueStatement(Java.ContinueStatement var1) throws EX;

      @Nullable
      R visitAssertStatement(Java.AssertStatement var1) throws EX;

      @Nullable
      R visitEmptyStatement(Java.EmptyStatement var1) throws EX;

      @Nullable
      R visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) throws EX;

      @Nullable
      R visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws EX;

      @Nullable
      R visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws EX;
   }

   public interface ConstructorInvocationVisitor<R, EX extends Throwable> {
      @Nullable
      R visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws EX;

      @Nullable
      R visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws EX;
   }

   public interface ElementValueVisitor<R, EX extends Throwable> {
      @Nullable
      R visitRvalue(Java.Rvalue var1) throws EX;

      @Nullable
      R visitAnnotation(Java.Annotation var1) throws EX;

      @Nullable
      R visitElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws EX;
   }

   public interface FieldDeclarationOrInitializerVisitor<R, EX extends Throwable> {
      @Nullable
      R visitInitializer(Java.Initializer var1) throws EX;

      @Nullable
      R visitFieldDeclaration(Java.FieldDeclaration var1) throws EX;
   }

   public interface FunctionDeclaratorVisitor<R, EX extends Throwable> {
      @Nullable
      R visitConstructorDeclarator(Java.ConstructorDeclarator var1) throws EX;

      @Nullable
      R visitMethodDeclarator(Java.MethodDeclarator var1) throws EX;
   }

   public interface ImportVisitor<R, EX extends Throwable> {
      @Nullable
      R visitSingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) throws EX;

      @Nullable
      R visitTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) throws EX;

      @Nullable
      R visitSingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) throws EX;

      @Nullable
      R visitStaticImportOnDemandDeclaration(Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1) throws EX;
   }

   public interface LambdaBodyVisitor<R, EX extends Throwable> {
      @Nullable
      R visitBlockLambdaBody(Java.BlockLambdaBody var1) throws EX;

      @Nullable
      R visitExpressionLambdaBody(Java.ExpressionLambdaBody var1) throws EX;
   }

   public interface LambdaParametersVisitor<R, EX extends Throwable> {
      @Nullable
      R visitIdentifierLambdaParameters(Java.IdentifierLambdaParameters var1) throws EX;

      @Nullable
      R visitFormalLambdaParameters(Java.FormalLambdaParameters var1) throws EX;

      @Nullable
      R visitInferredLambdaParameters(Java.InferredLambdaParameters var1) throws EX;
   }

   public interface LvalueVisitor<R, EX extends Throwable> {
      @Nullable
      R visitAmbiguousName(Java.AmbiguousName var1) throws EX;

      @Nullable
      R visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws EX;

      @Nullable
      R visitFieldAccess(Java.FieldAccess var1) throws EX;

      @Nullable
      R visitFieldAccessExpression(Java.FieldAccessExpression var1) throws EX;

      @Nullable
      R visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws EX;

      @Nullable
      R visitLocalVariableAccess(Java.LocalVariableAccess var1) throws EX;

      @Nullable
      R visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws EX;
   }

   public interface ModifierVisitor<R, EX extends Throwable> extends Visitor.AnnotationVisitor<R, EX> {
      @Nullable
      R visitAccessModifier(Java.AccessModifier var1) throws EX;
   }

   public interface ModuleDirectiveVisitor<R, EX extends Throwable> {
      @Nullable
      R visitRequiresModuleDirective(Java.RequiresModuleDirective var1) throws EX;

      @Nullable
      R visitExportsModuleDirective(Java.ExportsModuleDirective var1) throws EX;

      @Nullable
      R visitOpensModuleDirective(Java.OpensModuleDirective var1) throws EX;

      @Nullable
      R visitUsesModuleDirective(Java.UsesModuleDirective var1) throws EX;

      @Nullable
      R visitProvidesModuleDirective(Java.ProvidesModuleDirective var1) throws EX;
   }

   public interface RvalueVisitor<R, EX extends Throwable> {
      @Nullable
      R visitLvalue(Java.Lvalue var1) throws EX;

      @Nullable
      R visitArrayLength(Java.ArrayLength var1) throws EX;

      @Nullable
      R visitAssignment(Java.Assignment var1) throws EX;

      @Nullable
      R visitUnaryOperation(Java.UnaryOperation var1) throws EX;

      @Nullable
      R visitBinaryOperation(Java.BinaryOperation var1) throws EX;

      @Nullable
      R visitCast(Java.Cast var1) throws EX;

      @Nullable
      R visitClassLiteral(Java.ClassLiteral var1) throws EX;

      @Nullable
      R visitConditionalExpression(Java.ConditionalExpression var1) throws EX;

      @Nullable
      R visitCrement(Java.Crement var1) throws EX;

      @Nullable
      R visitInstanceof(Java.Instanceof var1) throws EX;

      @Nullable
      R visitMethodInvocation(Java.MethodInvocation var1) throws EX;

      @Nullable
      R visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws EX;

      @Nullable
      R visitIntegerLiteral(Java.IntegerLiteral var1) throws EX;

      @Nullable
      R visitFloatingPointLiteral(Java.FloatingPointLiteral var1) throws EX;

      @Nullable
      R visitBooleanLiteral(Java.BooleanLiteral var1) throws EX;

      @Nullable
      R visitCharacterLiteral(Java.CharacterLiteral var1) throws EX;

      @Nullable
      R visitStringLiteral(Java.StringLiteral var1) throws EX;

      @Nullable
      R visitTextBlock(Java.TextBlock var1) throws EX;

      @Nullable
      R visitNullLiteral(Java.NullLiteral var1) throws EX;

      @Nullable
      R visitSimpleConstant(Java.SimpleConstant var1) throws EX;

      @Nullable
      R visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws EX;

      @Nullable
      R visitNewArray(Java.NewArray var1) throws EX;

      @Nullable
      R visitNewInitializedArray(Java.NewInitializedArray var1) throws EX;

      @Nullable
      R visitNewClassInstance(Java.NewClassInstance var1) throws EX;

      @Nullable
      R visitParameterAccess(Java.ParameterAccess var1) throws EX;

      @Nullable
      R visitQualifiedThisReference(Java.QualifiedThisReference var1) throws EX;

      @Nullable
      R visitThisReference(Java.ThisReference var1) throws EX;

      @Nullable
      R visitLambdaExpression(Java.LambdaExpression var1) throws EX;

      @Nullable
      R visitMethodReference(Java.MethodReference var1) throws EX;

      @Nullable
      R visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws EX;

      @Nullable
      R visitArrayCreationReference(Java.ArrayCreationReference var1) throws EX;
   }

   public interface TryStatementResourceVisitor<R, EX extends Throwable> {
      @Nullable
      R visitLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1) throws EX;

      @Nullable
      R visitVariableAccessResource(Java.TryStatement.VariableAccessResource var1) throws EX;
   }

   public interface TypeArgumentVisitor<R, EX extends Throwable> {
      @Nullable
      R visitWildcard(Java.Wildcard var1) throws EX;

      @Nullable
      R visitReferenceType(Java.ReferenceType var1) throws EX;

      @Nullable
      R visitArrayType(Java.ArrayType var1) throws EX;
   }

   public interface TypeBodyDeclarationVisitor<R, EX extends Throwable> {
      @Nullable
      R visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws EX;

      @Nullable
      R visitMemberClassDeclaration(Java.MemberClassDeclaration var1) throws EX;

      @Nullable
      R visitInitializer(Java.Initializer var1) throws EX;

      @Nullable
      R visitFieldDeclaration(Java.FieldDeclaration var1) throws EX;

      @Nullable
      R visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws EX;

      @Nullable
      R visitFunctionDeclarator(Java.FunctionDeclarator var1) throws EX;

      @Nullable
      R visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws EX;
   }

   public interface TypeDeclarationVisitor<R, EX extends Throwable> {
      @Nullable
      R visitAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) throws EX;

      @Nullable
      R visitLocalClassDeclaration(Java.LocalClassDeclaration var1) throws EX;

      @Nullable
      R visitPackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) throws EX;

      @Nullable
      R visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws EX;

      @Nullable
      R visitPackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) throws EX;

      @Nullable
      R visitMemberClassDeclaration(Java.MemberClassDeclaration var1) throws EX;

      @Nullable
      R visitEnumConstant(Java.EnumConstant var1) throws EX;

      @Nullable
      R visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws EX;

      @Nullable
      R visitPackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) throws EX;

      @Nullable
      R visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws EX;

      @Nullable
      R visitPackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) throws EX;
   }

   public interface TypeVisitor<R, EX extends Throwable> {
      @Nullable
      R visitArrayType(Java.ArrayType var1) throws EX;

      @Nullable
      R visitPrimitiveType(Java.PrimitiveType var1) throws EX;

      @Nullable
      R visitReferenceType(Java.ReferenceType var1) throws EX;

      @Nullable
      R visitRvalueMemberType(Java.RvalueMemberType var1) throws EX;

      @Nullable
      R visitSimpleType(Java.SimpleType var1) throws EX;
   }
}
