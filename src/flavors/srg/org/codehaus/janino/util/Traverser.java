package org.codehaus.janino.util;

import org.codehaus.janino.Java;

public interface Traverser<EX extends Throwable> {
   void visitAbstractCompilationUnit(Java.AbstractCompilationUnit var1) throws EX;

   void visitImportDeclaration(Java.AbstractCompilationUnit.ImportDeclaration var1) throws EX;

   void visitTypeDeclaration(Java.TypeDeclaration var1) throws EX;

   void visitTypeBodyDeclaration(Java.TypeBodyDeclaration var1) throws EX;

   void visitBlockStatement(Java.BlockStatement var1) throws EX;

   void visitAtom(Java.Atom var1) throws EX;

   void visitElementValue(Java.ElementValue var1) throws EX;

   void visitAnnotation(Java.Annotation var1) throws EX;

   void traverseAbstractCompilationUnit(Java.AbstractCompilationUnit var1) throws EX;

   void traverseCompilationUnit(Java.CompilationUnit var1) throws EX;

   void traverseModularCompilationUnit(Java.ModularCompilationUnit var1) throws EX;

   void traverseSingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) throws EX;

   void traverseTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) throws EX;

   void traverseSingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) throws EX;

   void traverseStaticImportOnDemandDeclaration(Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1) throws EX;

   void traverseImportDeclaration(Java.AbstractCompilationUnit.ImportDeclaration var1) throws EX;

   void traverseAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) throws EX;

   void traverseLocalClassDeclaration(Java.LocalClassDeclaration var1) throws EX;

   void traversePackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) throws EX;

   void traverseMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws EX;

   void traversePackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) throws EX;

   void traverseMemberClassDeclaration(Java.MemberClassDeclaration var1) throws EX;

   void traverseConstructorDeclarator(Java.ConstructorDeclarator var1) throws EX;

   void traverseInitializer(Java.Initializer var1) throws EX;

   void traverseMethodDeclarator(Java.MethodDeclarator var1) throws EX;

   void traverseFieldDeclaration(Java.FieldDeclaration var1) throws EX;

   void traverseLabeledStatement(Java.LabeledStatement var1) throws EX;

   void traverseBlock(Java.Block var1) throws EX;

   void traverseExpressionStatement(Java.ExpressionStatement var1) throws EX;

   void traverseIfStatement(Java.IfStatement var1) throws EX;

   void traverseForStatement(Java.ForStatement var1) throws EX;

   void traverseForEachStatement(Java.ForEachStatement var1) throws EX;

   void traverseWhileStatement(Java.WhileStatement var1) throws EX;

   void traverseTryStatement(Java.TryStatement var1) throws EX;

   void traverseSwitchStatement(Java.SwitchStatement var1) throws EX;

   void traverseSynchronizedStatement(Java.SynchronizedStatement var1) throws EX;

   void traverseDoStatement(Java.DoStatement var1) throws EX;

   void traverseLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws EX;

   void traverseReturnStatement(Java.ReturnStatement var1) throws EX;

   void traverseThrowStatement(Java.ThrowStatement var1) throws EX;

   void traverseBreakStatement(Java.BreakStatement var1) throws EX;

   void traverseContinueStatement(Java.ContinueStatement var1) throws EX;

   void traverseAssertStatement(Java.AssertStatement var1) throws EX;

   void traverseEmptyStatement(Java.EmptyStatement var1) throws EX;

   void traverseLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) throws EX;

   void traversePackage(Java.Package var1) throws EX;

   void traverseArrayLength(Java.ArrayLength var1) throws EX;

   void traverseAssignment(Java.Assignment var1) throws EX;

   void traverseUnaryOperation(Java.UnaryOperation var1) throws EX;

   void traverseBinaryOperation(Java.BinaryOperation var1) throws EX;

   void traverseCast(Java.Cast var1) throws EX;

   void traverseClassLiteral(Java.ClassLiteral var1) throws EX;

   void traverseConditionalExpression(Java.ConditionalExpression var1) throws EX;

   void traverseCrement(Java.Crement var1) throws EX;

   void traverseInstanceof(Java.Instanceof var1) throws EX;

   void traverseMethodInvocation(Java.MethodInvocation var1) throws EX;

   void traverseSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws EX;

   void traverseLiteral(Java.Literal var1) throws EX;

   void traverseIntegerLiteral(Java.IntegerLiteral var1) throws EX;

   void traverseFloatingPointLiteral(Java.FloatingPointLiteral var1) throws EX;

   void traverseBooleanLiteral(Java.BooleanLiteral var1) throws EX;

   void traverseCharacterLiteral(Java.CharacterLiteral var1) throws EX;

   void traverseStringLiteral(Java.StringLiteral var1) throws EX;

   void traverseTextBlock(Java.TextBlock var1) throws EX;

   void traverseNullLiteral(Java.NullLiteral var1) throws EX;

   void traverseSimpleLiteral(Java.SimpleConstant var1) throws EX;

   void traverseNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws EX;

   void traverseNewArray(Java.NewArray var1) throws EX;

   void traverseNewInitializedArray(Java.NewInitializedArray var1) throws EX;

   void traverseArrayInitializerOrRvalue(Java.ArrayInitializerOrRvalue var1) throws EX;

   void traverseNewClassInstance(Java.NewClassInstance var1) throws EX;

   void traverseParameterAccess(Java.ParameterAccess var1) throws EX;

   void traverseQualifiedThisReference(Java.QualifiedThisReference var1) throws EX;

   void traverseThisReference(Java.ThisReference var1) throws EX;

   void traverseLambdaExpression(Java.LambdaExpression var1) throws EX;

   void traverseMethodReference(Java.MethodReference var1) throws EX;

   void traverseClassInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws EX;

   void traverseArrayCreationReference(Java.ArrayCreationReference var1) throws EX;

   void traverseArrayType(Java.ArrayType var1) throws EX;

   void traversePrimitiveType(Java.PrimitiveType var1) throws EX;

   void traverseReferenceType(Java.ReferenceType var1) throws EX;

   void traverseRvalueMemberType(Java.RvalueMemberType var1) throws EX;

   void traverseSimpleType(Java.SimpleType var1) throws EX;

   void traverseAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws EX;

   void traverseSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws EX;

   void traverseAmbiguousName(Java.AmbiguousName var1) throws EX;

   void traverseArrayAccessExpression(Java.ArrayAccessExpression var1) throws EX;

   void traverseFieldAccess(Java.FieldAccess var1) throws EX;

   void traverseFieldAccessExpression(Java.FieldAccessExpression var1) throws EX;

   void traverseSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws EX;

   void traverseLocalVariableAccess(Java.LocalVariableAccess var1) throws EX;

   void traverseParenthesizedExpression(Java.ParenthesizedExpression var1) throws EX;

   void traverseElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws EX;

   void traverseElementValue(Java.ElementValue var1) throws EX;

   void traverseSingleElementAnnotation(Java.SingleElementAnnotation var1) throws EX;

   void traverseAnnotation(Java.Annotation var1) throws EX;

   void traverseNormalAnnotation(Java.NormalAnnotation var1) throws EX;

   void traverseMarkerAnnotation(Java.MarkerAnnotation var1) throws EX;

   void traverseClassDeclaration(Java.AbstractClassDeclaration var1) throws EX;

   void traverseAbstractTypeDeclaration(Java.AbstractTypeDeclaration var1) throws EX;

   void traverseNamedClassDeclaration(Java.NamedClassDeclaration var1) throws EX;

   void traverseInterfaceDeclaration(Java.InterfaceDeclaration var1) throws EX;

   void traverseFunctionDeclarator(Java.FunctionDeclarator var1) throws EX;

   void traverseFormalParameters(Java.FunctionDeclarator.FormalParameters var1) throws EX;

   void traverseFormalParameter(Java.FunctionDeclarator.FormalParameter var1) throws EX;

   void traverseAbstractTypeBodyDeclaration(Java.AbstractTypeBodyDeclaration var1) throws EX;

   void traverseStatement(Java.Statement var1) throws EX;

   void traverseBreakableStatement(Java.BreakableStatement var1) throws EX;

   void traverseContinuableStatement(Java.ContinuableStatement var1) throws EX;

   void traverseRvalue(Java.Rvalue var1) throws EX;

   void traverseBooleanRvalue(Java.BooleanRvalue var1) throws EX;

   void traverseInvocation(Java.Invocation var1) throws EX;

   void traverseConstructorInvocation(Java.ConstructorInvocation var1) throws EX;

   void traverseEnumConstant(Java.EnumConstant var1) throws EX;

   void traversePackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) throws EX;

   void traverseMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws EX;

   void traversePackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) throws EX;

   void traverseMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws EX;

   void traverseLvalue(Java.Lvalue var1) throws EX;

   void traverseType(Java.Type var1) throws EX;

   void traverseAtom(Java.Atom var1) throws EX;

   void traverseLocated(Java.Located var1) throws EX;

   void traverseLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1) throws EX;

   void traverseVariableAccessResource(Java.TryStatement.VariableAccessResource var1) throws EX;
}
