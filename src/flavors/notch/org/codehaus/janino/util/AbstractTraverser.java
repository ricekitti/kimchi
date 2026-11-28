package org.codehaus.janino.util;

import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.Java;
import org.codehaus.janino.Visitor;

public class AbstractTraverser<EX extends Throwable> implements Traverser<EX> {
   private final Traverser<EX> delegate;
   private final Visitor.AbstractCompilationUnitVisitor<Void, EX> abstractCompilationUnitTraverser = new Visitor.AbstractCompilationUnitVisitor<Void, EX>() {
      @Nullable
      public Void visitCompilationUnit(Java.CompilationUnit var1) throws EX {
         AbstractTraverser.this.delegate.traverseCompilationUnit(var1);
         return null;
      }

      @Nullable
      public Void visitModularCompilationUnit(Java.ModularCompilationUnit var1) throws EX {
         AbstractTraverser.this.delegate.traverseModularCompilationUnit(var1);
         return null;
      }
   };
   private final Visitor.ImportVisitor<Void, EX> importTraverser = new Visitor.ImportVisitor<Void, EX>() {
      @Nullable
      public Void visitSingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseSingleTypeImportDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseTypeImportOnDemandDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitSingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseSingleStaticImportDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitStaticImportOnDemandDeclaration(Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseStaticImportOnDemandDeclaration(var1);
         return null;
      }
   };
   private final Visitor.TypeDeclarationVisitor<Void, EX> typeDeclarationTraverser = new Visitor.TypeDeclarationVisitor<Void, EX>() {
      @Nullable
      public Void visitAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseAnonymousClassDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitLocalClassDeclaration(Java.LocalClassDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseLocalClassDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitPackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traversePackageMemberClassDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitPackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traversePackageMemberInterfaceDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitEnumConstant(Java.EnumConstant var1) throws EX {
         AbstractTraverser.this.delegate.traverseEnumConstant(var1);
         return null;
      }

      @Nullable
      public Void visitPackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traversePackageMemberEnumDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberAnnotationTypeDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitPackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traversePackageMemberAnnotationTypeDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberEnumDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberInterfaceDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberClassDeclaration(Java.MemberClassDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberClassDeclaration(var1);
         return null;
      }
   };
   private final Visitor.RvalueVisitor<Void, EX> rvalueTraverser = new Visitor.RvalueVisitor<Void, EX>() {
      @Nullable
      public Void visitLvalue(Java.Lvalue var1) throws EX {
         var1.accept(new Visitor.LvalueVisitor<Void, EX>() {
            @Nullable
            public Void visitAmbiguousName(Java.AmbiguousName var1) throws EX {
               AbstractTraverser.this.delegate.traverseAmbiguousName(var1);
               return null;
            }

            @Nullable
            public Void visitArrayAccessExpression(Java.ArrayAccessExpression var1) throws EX {
               AbstractTraverser.this.delegate.traverseArrayAccessExpression(var1);
               return null;
            }

            @Nullable
            public Void visitFieldAccess(Java.FieldAccess var1) throws EX {
               AbstractTraverser.this.delegate.traverseFieldAccess(var1);
               return null;
            }

            @Nullable
            public Void visitFieldAccessExpression(Java.FieldAccessExpression var1) throws EX {
               AbstractTraverser.this.delegate.traverseFieldAccessExpression(var1);
               return null;
            }

            @Nullable
            public Void visitSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws EX {
               AbstractTraverser.this.delegate.traverseSuperclassFieldAccessExpression(var1);
               return null;
            }

            @Nullable
            public Void visitLocalVariableAccess(Java.LocalVariableAccess var1) throws EX {
               AbstractTraverser.this.delegate.traverseLocalVariableAccess(var1);
               return null;
            }

            @Nullable
            public Void visitParenthesizedExpression(Java.ParenthesizedExpression var1) throws EX {
               AbstractTraverser.this.delegate.traverseParenthesizedExpression(var1);
               return null;
            }
         });
         return null;
      }

      @Nullable
      public Void visitArrayLength(Java.ArrayLength var1) throws EX {
         AbstractTraverser.this.delegate.traverseArrayLength(var1);
         return null;
      }

      @Nullable
      public Void visitAssignment(Java.Assignment var1) throws EX {
         AbstractTraverser.this.delegate.traverseAssignment(var1);
         return null;
      }

      @Nullable
      public Void visitUnaryOperation(Java.UnaryOperation var1) throws EX {
         AbstractTraverser.this.delegate.traverseUnaryOperation(var1);
         return null;
      }

      @Nullable
      public Void visitBinaryOperation(Java.BinaryOperation var1) throws EX {
         AbstractTraverser.this.delegate.traverseBinaryOperation(var1);
         return null;
      }

      @Nullable
      public Void visitCast(Java.Cast var1) throws EX {
         AbstractTraverser.this.delegate.traverseCast(var1);
         return null;
      }

      @Nullable
      public Void visitClassLiteral(Java.ClassLiteral var1) throws EX {
         AbstractTraverser.this.delegate.traverseClassLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitConditionalExpression(Java.ConditionalExpression var1) throws EX {
         AbstractTraverser.this.delegate.traverseConditionalExpression(var1);
         return null;
      }

      @Nullable
      public Void visitCrement(Java.Crement var1) throws EX {
         AbstractTraverser.this.delegate.traverseCrement(var1);
         return null;
      }

      @Nullable
      public Void visitInstanceof(Java.Instanceof var1) throws EX {
         AbstractTraverser.this.delegate.traverseInstanceof(var1);
         return null;
      }

      @Nullable
      public Void visitMethodInvocation(Java.MethodInvocation var1) throws EX {
         AbstractTraverser.this.delegate.traverseMethodInvocation(var1);
         return null;
      }

      @Nullable
      public Void visitSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws EX {
         AbstractTraverser.this.delegate.traverseSuperclassMethodInvocation(var1);
         return null;
      }

      @Nullable
      public Void visitIntegerLiteral(Java.IntegerLiteral var1) throws EX {
         AbstractTraverser.this.delegate.traverseIntegerLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitFloatingPointLiteral(Java.FloatingPointLiteral var1) throws EX {
         AbstractTraverser.this.delegate.traverseFloatingPointLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitBooleanLiteral(Java.BooleanLiteral var1) throws EX {
         AbstractTraverser.this.delegate.traverseBooleanLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitCharacterLiteral(Java.CharacterLiteral var1) throws EX {
         AbstractTraverser.this.delegate.traverseCharacterLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitStringLiteral(Java.StringLiteral var1) throws EX {
         AbstractTraverser.this.delegate.traverseStringLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitTextBlock(Java.TextBlock var1) throws EX {
         AbstractTraverser.this.delegate.traverseTextBlock(var1);
         return null;
      }

      @Nullable
      public Void visitNullLiteral(Java.NullLiteral var1) throws EX {
         AbstractTraverser.this.delegate.traverseNullLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitSimpleConstant(Java.SimpleConstant var1) throws EX {
         AbstractTraverser.this.delegate.traverseSimpleLiteral(var1);
         return null;
      }

      @Nullable
      public Void visitNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws EX {
         AbstractTraverser.this.delegate.traverseNewAnonymousClassInstance(var1);
         return null;
      }

      @Nullable
      public Void visitNewArray(Java.NewArray var1) throws EX {
         AbstractTraverser.this.delegate.traverseNewArray(var1);
         return null;
      }

      @Nullable
      public Void visitNewInitializedArray(Java.NewInitializedArray var1) throws EX {
         AbstractTraverser.this.delegate.traverseNewInitializedArray(var1);
         return null;
      }

      @Nullable
      public Void visitNewClassInstance(Java.NewClassInstance var1) throws EX {
         AbstractTraverser.this.delegate.traverseNewClassInstance(var1);
         return null;
      }

      @Nullable
      public Void visitParameterAccess(Java.ParameterAccess var1) throws EX {
         AbstractTraverser.this.delegate.traverseParameterAccess(var1);
         return null;
      }

      @Nullable
      public Void visitQualifiedThisReference(Java.QualifiedThisReference var1) throws EX {
         AbstractTraverser.this.delegate.traverseQualifiedThisReference(var1);
         return null;
      }

      @Nullable
      public Void visitThisReference(Java.ThisReference var1) throws EX {
         AbstractTraverser.this.delegate.traverseThisReference(var1);
         return null;
      }

      @Nullable
      public Void visitLambdaExpression(Java.LambdaExpression var1) throws EX {
         AbstractTraverser.this.delegate.traverseLambdaExpression(var1);
         return null;
      }

      @Nullable
      public Void visitMethodReference(Java.MethodReference var1) throws EX {
         AbstractTraverser.this.delegate.traverseMethodReference(var1);
         return null;
      }

      @Nullable
      public Void visitInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws EX {
         AbstractTraverser.this.delegate.traverseClassInstanceCreationReference(var1);
         return null;
      }

      @Nullable
      public Void visitArrayCreationReference(Java.ArrayCreationReference var1) throws EX {
         AbstractTraverser.this.delegate.traverseArrayCreationReference(var1);
         return null;
      }
   };
   private final Visitor.TypeBodyDeclarationVisitor<Void, EX> typeBodyDeclarationTraverser = new Visitor.TypeBodyDeclarationVisitor<Void, EX>() {
      @Nullable
      public Void visitFunctionDeclarator(Java.FunctionDeclarator var1) throws EX {
         var1.accept(new Visitor.FunctionDeclaratorVisitor<Void, EX>() {
            @Nullable
            public Void visitConstructorDeclarator(Java.ConstructorDeclarator var1) throws EX {
               AbstractTraverser.this.delegate.traverseConstructorDeclarator(var1);
               return null;
            }

            @Nullable
            public Void visitMethodDeclarator(Java.MethodDeclarator var1) throws EX {
               AbstractTraverser.this.delegate.traverseMethodDeclarator(var1);
               return null;
            }
         });
         return null;
      }

      @Nullable
      public Void visitMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberAnnotationTypeDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberInterfaceDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberClassDeclaration(Java.MemberClassDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberClassDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseMemberEnumDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitInitializer(Java.Initializer var1) throws EX {
         AbstractTraverser.this.delegate.traverseInitializer(var1);
         return null;
      }

      @Nullable
      public Void visitFieldDeclaration(Java.FieldDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseFieldDeclaration(var1);
         return null;
      }
   };
   private final Visitor.BlockStatementVisitor<Void, EX> blockStatementTraverser = new Visitor.BlockStatementVisitor<Void, EX>() {
      @Nullable
      public Void visitInitializer(Java.Initializer var1) throws EX {
         AbstractTraverser.this.delegate.traverseInitializer(var1);
         return null;
      }

      @Nullable
      public Void visitFieldDeclaration(Java.FieldDeclaration var1) throws EX {
         AbstractTraverser.this.delegate.traverseFieldDeclaration(var1);
         return null;
      }

      @Nullable
      public Void visitLabeledStatement(Java.LabeledStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseLabeledStatement(var1);
         return null;
      }

      @Nullable
      public Void visitBlock(Java.Block var1) throws EX {
         AbstractTraverser.this.delegate.traverseBlock(var1);
         return null;
      }

      @Nullable
      public Void visitExpressionStatement(Java.ExpressionStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseExpressionStatement(var1);
         return null;
      }

      @Nullable
      public Void visitIfStatement(Java.IfStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseIfStatement(var1);
         return null;
      }

      @Nullable
      public Void visitForStatement(Java.ForStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseForStatement(var1);
         return null;
      }

      @Nullable
      public Void visitForEachStatement(Java.ForEachStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseForEachStatement(var1);
         return null;
      }

      @Nullable
      public Void visitWhileStatement(Java.WhileStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseWhileStatement(var1);
         return null;
      }

      @Nullable
      public Void visitTryStatement(Java.TryStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseTryStatement(var1);
         return null;
      }

      @Nullable
      public Void visitSwitchStatement(Java.SwitchStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseSwitchStatement(var1);
         return null;
      }

      @Nullable
      public Void visitSynchronizedStatement(Java.SynchronizedStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseSynchronizedStatement(var1);
         return null;
      }

      @Nullable
      public Void visitDoStatement(Java.DoStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseDoStatement(var1);
         return null;
      }

      @Nullable
      public Void visitLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseLocalVariableDeclarationStatement(var1);
         return null;
      }

      @Nullable
      public Void visitReturnStatement(Java.ReturnStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseReturnStatement(var1);
         return null;
      }

      @Nullable
      public Void visitThrowStatement(Java.ThrowStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseThrowStatement(var1);
         return null;
      }

      @Nullable
      public Void visitBreakStatement(Java.BreakStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseBreakStatement(var1);
         return null;
      }

      @Nullable
      public Void visitContinueStatement(Java.ContinueStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseContinueStatement(var1);
         return null;
      }

      @Nullable
      public Void visitAssertStatement(Java.AssertStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseAssertStatement(var1);
         return null;
      }

      @Nullable
      public Void visitEmptyStatement(Java.EmptyStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseEmptyStatement(var1);
         return null;
      }

      @Nullable
      public Void visitLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) throws EX {
         AbstractTraverser.this.delegate.traverseLocalClassDeclarationStatement(var1);
         return null;
      }

      @Nullable
      public Void visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws EX {
         AbstractTraverser.this.delegate.traverseAlternateConstructorInvocation(var1);
         return null;
      }

      @Nullable
      public Void visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws EX {
         AbstractTraverser.this.delegate.traverseSuperConstructorInvocation(var1);
         return null;
      }
   };
   private final Visitor.AtomVisitor<Void, EX> atomTraverser = new Visitor.AtomVisitor<Void, EX>() {
      @Nullable
      public Void visitRvalue(Java.Rvalue var1) throws EX {
         var1.accept(AbstractTraverser.this.rvalueTraverser);
         return null;
      }

      @Nullable
      public Void visitPackage(Java.Package var1) throws EX {
         AbstractTraverser.this.delegate.traversePackage(var1);
         return null;
      }

      @Nullable
      public Void visitType(Java.Type var1) throws EX {
         var1.accept(new Visitor.TypeVisitor<Void, EX>() {
            @Nullable
            public Void visitArrayType(Java.ArrayType var1) throws EX {
               AbstractTraverser.this.delegate.traverseArrayType(var1);
               return null;
            }

            @Nullable
            public Void visitPrimitiveType(Java.PrimitiveType var1) throws EX {
               AbstractTraverser.this.delegate.traversePrimitiveType(var1);
               return null;
            }

            @Nullable
            public Void visitReferenceType(Java.ReferenceType var1) throws EX {
               AbstractTraverser.this.delegate.traverseReferenceType(var1);
               return null;
            }

            @Nullable
            public Void visitRvalueMemberType(Java.RvalueMemberType var1) throws EX {
               AbstractTraverser.this.delegate.traverseRvalueMemberType(var1);
               return null;
            }

            @Nullable
            public Void visitSimpleType(Java.SimpleType var1) throws EX {
               AbstractTraverser.this.delegate.traverseSimpleType(var1);
               return null;
            }
         });
         return null;
      }

      @Nullable
      public Void visitConstructorInvocation(Java.ConstructorInvocation var1) throws EX {
         var1.accept(new Visitor.ConstructorInvocationVisitor<Void, EX>() {
            @Nullable
            public Void visitAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws EX {
               AbstractTraverser.this.delegate.traverseAlternateConstructorInvocation(var1);
               return null;
            }

            @Nullable
            public Void visitSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws EX {
               AbstractTraverser.this.delegate.traverseSuperConstructorInvocation(var1);
               return null;
            }
         });
         return null;
      }
   };
   private final Visitor.ArrayInitializerOrRvalueVisitor<Void, EX> arrayInitializerOrRvalueTraverser = new Visitor.ArrayInitializerOrRvalueVisitor<Void, EX>() {
      @Nullable
      public Void visitArrayInitializer(Java.ArrayInitializer var1) throws EX {
         for (Java.ArrayInitializerOrRvalue var5 : var1.values) {
            AbstractTraverser.this.traverseArrayInitializerOrRvalue(var5);
         }

         return null;
      }

      @Nullable
      public Void visitRvalue(Java.Rvalue var1) throws EX {
         AbstractTraverser.this.traverseRvalue(var1);
         return null;
      }
   };
   private final Visitor.ElementValueVisitor<Void, EX> elementValueTraverser = new Visitor.ElementValueVisitor<Void, EX>() {
      @Nullable
      public Void visitRvalue(Java.Rvalue var1) throws EX {
         var1.accept(AbstractTraverser.this.rvalueTraverser);
         return null;
      }

      @Nullable
      public Void visitElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws EX {
         AbstractTraverser.this.delegate.traverseElementValueArrayInitializer(var1);
         return null;
      }

      @Nullable
      public Void visitAnnotation(Java.Annotation var1) throws EX {
         AbstractTraverser.this.delegate.traverseAnnotation(var1);
         return null;
      }
   };
   private final Visitor.AnnotationVisitor<Void, EX> annotationTraverser = new Visitor.AnnotationVisitor<Void, EX>() {
      @Nullable
      public Void visitMarkerAnnotation(Java.MarkerAnnotation var1) throws EX {
         AbstractTraverser.this.delegate.traverseMarkerAnnotation(var1);
         return null;
      }

      @Nullable
      public Void visitNormalAnnotation(Java.NormalAnnotation var1) throws EX {
         AbstractTraverser.this.delegate.traverseNormalAnnotation(var1);
         return null;
      }

      @Nullable
      public Void visitSingleElementAnnotation(Java.SingleElementAnnotation var1) throws EX {
         AbstractTraverser.this.delegate.traverseSingleElementAnnotation(var1);
         return null;
      }
   };
   private final Visitor.TryStatementResourceVisitor<Void, EX> resourceTraverser = new Visitor.TryStatementResourceVisitor<Void, EX>() {
      @Nullable
      public Void visitLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1) throws EX {
         AbstractTraverser.this.delegate.traverseLocalVariableDeclaratorResource(var1);
         return null;
      }

      @Nullable
      public Void visitVariableAccessResource(Java.TryStatement.VariableAccessResource var1) throws EX {
         AbstractTraverser.this.delegate.traverseVariableAccessResource(var1);
         return null;
      }
   };

   public AbstractTraverser() {
      this.delegate = this;
   }

   public AbstractTraverser(Traverser<EX> var1) {
      this.delegate = var1;
   }

   @Override
   public void visitAbstractCompilationUnit(Java.AbstractCompilationUnit var1) throws EX {
      var1.accept(this.abstractCompilationUnitTraverser);
   }

   @Override
   public void visitImportDeclaration(Java.AbstractCompilationUnit.ImportDeclaration var1) throws EX {
      var1.accept(this.importTraverser);
   }

   @Override
   public void visitTypeDeclaration(Java.TypeDeclaration var1) throws EX {
      var1.accept(this.typeDeclarationTraverser);
   }

   @Override
   public void visitTypeBodyDeclaration(Java.TypeBodyDeclaration var1) throws EX {
      var1.accept(this.typeBodyDeclarationTraverser);
   }

   @Override
   public void visitBlockStatement(Java.BlockStatement var1) throws EX {
      var1.accept(this.blockStatementTraverser);
   }

   @Override
   public void visitAtom(Java.Atom var1) throws EX {
      var1.accept(this.atomTraverser);
   }

   @Override
   public void visitElementValue(Java.ElementValue var1) throws EX {
      var1.accept(this.elementValueTraverser);
   }

   @Override
   public void visitAnnotation(Java.Annotation var1) throws EX {
      var1.accept(this.annotationTraverser);
   }

   @Override
   public void traverseAbstractCompilationUnit(Java.AbstractCompilationUnit var1) throws EX {
   }

   @Override
   public void traverseCompilationUnit(Java.CompilationUnit var1) throws EX {
      for (Java.AbstractCompilationUnit.ImportDeclaration var5 : var1.importDeclarations) {
         var5.accept(this.importTraverser);
      }

      for (Java.PackageMemberTypeDeclaration var7 : var1.packageMemberTypeDeclarations) {
         var7.accept(this.typeDeclarationTraverser);
      }
   }

   @Override
   public void traverseModularCompilationUnit(Java.ModularCompilationUnit var1) throws EX {
      for (Java.AbstractCompilationUnit.ImportDeclaration var5 : var1.importDeclarations) {
         var5.accept(this.importTraverser);
      }
   }

   @Override
   public void traverseSingleTypeImportDeclaration(Java.AbstractCompilationUnit.SingleTypeImportDeclaration var1) throws EX {
      this.traverseImportDeclaration(var1);
   }

   @Override
   public void traverseTypeImportOnDemandDeclaration(Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration var1) throws EX {
      this.traverseImportDeclaration(var1);
   }

   @Override
   public void traverseSingleStaticImportDeclaration(Java.AbstractCompilationUnit.SingleStaticImportDeclaration var1) throws EX {
      this.traverseImportDeclaration(var1);
   }

   @Override
   public void traverseStaticImportOnDemandDeclaration(Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration var1) throws EX {
      this.traverseImportDeclaration(var1);
   }

   @Override
   public void traverseImportDeclaration(Java.AbstractCompilationUnit.ImportDeclaration var1) throws EX {
      this.traverseLocated(var1);
   }

   @Override
   public void traverseAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1) throws EX {
      var1.baseType.accept(this.atomTraverser);
      this.traverseClassDeclaration(var1);
   }

   @Override
   public void traverseLocalClassDeclaration(Java.LocalClassDeclaration var1) throws EX {
      this.traverseNamedClassDeclaration(var1);
   }

   @Override
   public void traversePackageMemberClassDeclaration(Java.PackageMemberClassDeclaration var1) throws EX {
      this.traverseNamedClassDeclaration(var1);
   }

   @Override
   public void traverseMemberInterfaceDeclaration(Java.MemberInterfaceDeclaration var1) throws EX {
      this.traverseInterfaceDeclaration(var1);
   }

   @Override
   public void traversePackageMemberInterfaceDeclaration(Java.PackageMemberInterfaceDeclaration var1) throws EX {
      this.traverseInterfaceDeclaration(var1);
   }

   @Override
   public void traverseMemberClassDeclaration(Java.MemberClassDeclaration var1) throws EX {
      this.traverseNamedClassDeclaration(var1);
   }

   @Override
   public void traverseConstructorDeclarator(Java.ConstructorDeclarator var1) throws EX {
      if (var1.constructorInvocation != null) {
         var1.constructorInvocation.accept(this.blockStatementTraverser);
      }

      this.traverseFunctionDeclarator(var1);
   }

   @Override
   public void traverseInitializer(Java.Initializer var1) throws EX {
      var1.block.accept(this.blockStatementTraverser);
      this.traverseAbstractTypeBodyDeclaration(var1);
   }

   @Override
   public void traverseMethodDeclarator(Java.MethodDeclarator var1) throws EX {
      this.traverseFunctionDeclarator(var1);
   }

   @Override
   public void traverseFieldDeclaration(Java.FieldDeclaration var1) throws EX {
      var1.type.accept(this.atomTraverser);

      for (Java.VariableDeclarator var5 : var1.variableDeclarators) {
         Java.ArrayInitializerOrRvalue var6 = var5.initializer;
         if (var6 != null) {
            this.traverseArrayInitializerOrRvalue(var6);
         }
      }

      this.traverseStatement(var1);
   }

   @Override
   public void traverseLabeledStatement(Java.LabeledStatement var1) throws EX {
      var1.body.accept(this.blockStatementTraverser);
      this.traverseBreakableStatement(var1);
   }

   @Override
   public void traverseBlock(Java.Block var1) throws EX {
      for (Java.BlockStatement var3 : var1.statements) {
         var3.accept(this.blockStatementTraverser);
      }

      this.traverseStatement(var1);
   }

   @Override
   public void traverseExpressionStatement(Java.ExpressionStatement var1) throws EX {
      var1.rvalue.accept(this.rvalueTraverser);
      this.traverseStatement(var1);
   }

   @Override
   public void traverseIfStatement(Java.IfStatement var1) throws EX {
      var1.condition.accept(this.rvalueTraverser);
      var1.thenStatement.accept(this.blockStatementTraverser);
      if (var1.elseStatement != null) {
         var1.elseStatement.accept(this.blockStatementTraverser);
      }

      this.traverseStatement(var1);
   }

   @Override
   public void traverseForStatement(Java.ForStatement var1) throws EX {
      if (var1.init != null) {
         var1.init.accept(this.blockStatementTraverser);
      }

      if (var1.condition != null) {
         var1.condition.accept(this.rvalueTraverser);
      }

      if (var1.update != null) {
         for (Java.Rvalue var5 : var1.update) {
            var5.accept(this.rvalueTraverser);
         }
      }

      var1.body.accept(this.blockStatementTraverser);
      this.traverseContinuableStatement(var1);
   }

   @Override
   public void traverseForEachStatement(Java.ForEachStatement var1) throws EX {
      this.traverseFormalParameter(var1.currentElement);
      var1.expression.accept(this.rvalueTraverser);
      var1.body.accept(this.blockStatementTraverser);
      this.traverseContinuableStatement(var1);
   }

   @Override
   public void traverseWhileStatement(Java.WhileStatement var1) throws EX {
      var1.condition.accept(this.rvalueTraverser);
      var1.body.accept(this.blockStatementTraverser);
      this.traverseContinuableStatement(var1);
   }

   @Override
   public void traverseTryStatement(Java.TryStatement var1) throws EX {
      for (Java.TryStatement.Resource var3 : var1.resources) {
         var3.accept(this.resourceTraverser);
      }

      var1.body.accept(this.blockStatementTraverser);

      for (Java.CatchClause var5 : var1.catchClauses) {
         var5.body.accept(this.blockStatementTraverser);
      }

      if (var1.finallY != null) {
         var1.finallY.accept(this.blockStatementTraverser);
      }

      this.traverseStatement(var1);
   }

   @Override
   public void traverseSwitchStatement(Java.SwitchStatement var1) throws EX {
      var1.condition.accept(this.rvalueTraverser);

      for (Java.SwitchStatement.SwitchBlockStatementGroup var3 : var1.sbsgs) {
         for (Java.Rvalue var5 : var3.caseLabels) {
            var5.accept(this.rvalueTraverser);
         }

         for (Java.BlockStatement var7 : var3.blockStatements) {
            var7.accept(this.blockStatementTraverser);
         }

         this.traverseLocated(var3);
      }

      this.traverseBreakableStatement(var1);
   }

   @Override
   public void traverseSynchronizedStatement(Java.SynchronizedStatement var1) throws EX {
      var1.expression.accept(this.rvalueTraverser);
      var1.body.accept(this.blockStatementTraverser);
      this.traverseStatement(var1);
   }

   @Override
   public void traverseDoStatement(Java.DoStatement var1) throws EX {
      var1.body.accept(this.blockStatementTraverser);
      var1.condition.accept(this.rvalueTraverser);
      this.traverseContinuableStatement(var1);
   }

   @Override
   public void traverseLocalVariableDeclarationStatement(Java.LocalVariableDeclarationStatement var1) throws EX {
      var1.type.accept(this.atomTraverser);

      for (Java.VariableDeclarator var5 : var1.variableDeclarators) {
         Java.ArrayInitializerOrRvalue var6 = var5.initializer;
         if (var6 != null) {
            this.traverseArrayInitializerOrRvalue(var6);
         }
      }

      this.traverseStatement(var1);
   }

   @Override
   public void traverseReturnStatement(Java.ReturnStatement var1) throws EX {
      if (var1.returnValue != null) {
         var1.returnValue.accept(this.rvalueTraverser);
      }

      this.traverseStatement(var1);
   }

   @Override
   public void traverseThrowStatement(Java.ThrowStatement var1) throws EX {
      var1.expression.accept(this.rvalueTraverser);
      this.traverseStatement(var1);
   }

   @Override
   public void traverseBreakStatement(Java.BreakStatement var1) throws EX {
      this.traverseStatement(var1);
   }

   @Override
   public void traverseContinueStatement(Java.ContinueStatement var1) throws EX {
      this.traverseStatement(var1);
   }

   @Override
   public void traverseAssertStatement(Java.AssertStatement var1) throws EX {
      var1.expression1.accept(this.rvalueTraverser);
      if (var1.expression2 != null) {
         var1.expression2.accept(this.rvalueTraverser);
      }

      this.traverseStatement(var1);
   }

   @Override
   public void traverseEmptyStatement(Java.EmptyStatement var1) throws EX {
      this.traverseStatement(var1);
   }

   @Override
   public void traverseLocalClassDeclarationStatement(Java.LocalClassDeclarationStatement var1) throws EX {
      var1.lcd.accept(this.typeDeclarationTraverser);
      this.traverseStatement(var1);
   }

   @Override
   public void traversePackage(Java.Package var1) throws EX {
      this.traverseAtom(var1);
   }

   @Override
   public void traverseArrayLength(Java.ArrayLength var1) throws EX {
      var1.lhs.accept(this.rvalueTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseAssignment(Java.Assignment var1) throws EX {
      var1.lhs.accept(this.rvalueTraverser);
      var1.rhs.accept(this.rvalueTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseUnaryOperation(Java.UnaryOperation var1) throws EX {
      var1.operand.accept(this.rvalueTraverser);
      this.traverseBooleanRvalue(var1);
   }

   @Override
   public void traverseBinaryOperation(Java.BinaryOperation var1) throws EX {
      var1.lhs.accept(this.rvalueTraverser);
      var1.rhs.accept(this.rvalueTraverser);
      this.traverseBooleanRvalue(var1);
   }

   @Override
   public void traverseCast(Java.Cast var1) throws EX {
      var1.targetType.accept(this.atomTraverser);
      var1.value.accept(this.rvalueTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseClassLiteral(Java.ClassLiteral var1) throws EX {
      var1.type.accept(this.atomTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseConditionalExpression(Java.ConditionalExpression var1) throws EX {
      var1.lhs.accept(this.rvalueTraverser);
      var1.mhs.accept(this.rvalueTraverser);
      var1.rhs.accept(this.rvalueTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseCrement(Java.Crement var1) throws EX {
      var1.operand.accept(this.rvalueTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseInstanceof(Java.Instanceof var1) throws EX {
      var1.lhs.accept(this.rvalueTraverser);
      var1.rhs.accept(this.atomTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseMethodInvocation(Java.MethodInvocation var1) throws EX {
      if (var1.target != null) {
         var1.target.accept(this.atomTraverser);
      }

      this.traverseInvocation(var1);
   }

   @Override
   public void traverseSuperclassMethodInvocation(Java.SuperclassMethodInvocation var1) throws EX {
      this.traverseInvocation(var1);
   }

   @Override
   public void traverseLiteral(Java.Literal var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseIntegerLiteral(Java.IntegerLiteral var1) throws EX {
      this.traverseLiteral(var1);
   }

   @Override
   public void traverseFloatingPointLiteral(Java.FloatingPointLiteral var1) throws EX {
      this.traverseLiteral(var1);
   }

   @Override
   public void traverseBooleanLiteral(Java.BooleanLiteral var1) throws EX {
      this.traverseLiteral(var1);
   }

   @Override
   public void traverseCharacterLiteral(Java.CharacterLiteral var1) throws EX {
      this.traverseLiteral(var1);
   }

   @Override
   public void traverseStringLiteral(Java.StringLiteral var1) throws EX {
      this.traverseLiteral(var1);
   }

   @Override
   public void traverseTextBlock(Java.TextBlock var1) throws EX {
      this.traverseLiteral(var1);
   }

   @Override
   public void traverseNullLiteral(Java.NullLiteral var1) throws EX {
      this.traverseLiteral(var1);
   }

   @Override
   public void traverseSimpleLiteral(Java.SimpleConstant var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseNewAnonymousClassInstance(Java.NewAnonymousClassInstance var1) throws EX {
      if (var1.qualification != null) {
         var1.qualification.accept(this.rvalueTraverser);
      }

      var1.anonymousClassDeclaration.accept(this.typeDeclarationTraverser);

      for (Java.Rvalue var5 : var1.arguments) {
         var5.accept(this.rvalueTraverser);
      }

      this.traverseRvalue(var1);
   }

   @Override
   public void traverseNewArray(Java.NewArray var1) throws EX {
      var1.type.accept(this.atomTraverser);

      for (Java.Rvalue var5 : var1.dimExprs) {
         var5.accept(this.rvalueTraverser);
      }

      this.traverseRvalue(var1);
   }

   @Override
   public void traverseNewInitializedArray(Java.NewInitializedArray var1) throws EX {
      assert var1.arrayType != null;
      var1.arrayType.accept(this.atomTraverser);
      this.traverseArrayInitializerOrRvalue(var1.arrayInitializer);
   }

   @Override
   public void traverseArrayInitializerOrRvalue(Java.ArrayInitializerOrRvalue var1) throws EX {
      var1.accept(this.arrayInitializerOrRvalueTraverser);
   }

   @Override
   public void traverseNewClassInstance(Java.NewClassInstance var1) throws EX {
      if (var1.qualification != null) {
         var1.qualification.accept(this.rvalueTraverser);
      }

      if (var1.type != null) {
         var1.type.accept(this.atomTraverser);
      }

      for (Java.Rvalue var5 : var1.arguments) {
         var5.accept(this.rvalueTraverser);
      }

      this.traverseRvalue(var1);
   }

   @Override
   public void traverseParameterAccess(Java.ParameterAccess var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseQualifiedThisReference(Java.QualifiedThisReference var1) throws EX {
      var1.qualification.accept(this.atomTraverser);
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseThisReference(Java.ThisReference var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseLambdaExpression(Java.LambdaExpression var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseMethodReference(Java.MethodReference var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseClassInstanceCreationReference(Java.ClassInstanceCreationReference var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseArrayCreationReference(Java.ArrayCreationReference var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseArrayType(Java.ArrayType var1) throws EX {
      var1.componentType.accept(this.atomTraverser);
      this.traverseType(var1);
   }

   @Override
   public void traversePrimitiveType(Java.PrimitiveType var1) throws EX {
      this.traverseType(var1);
   }

   @Override
   public void traverseReferenceType(Java.ReferenceType var1) throws EX {
      for (Java.Annotation var5 : var1.annotations) {
         this.visitAnnotation(var5);
      }

      this.traverseType(var1);
   }

   @Override
   public void traverseRvalueMemberType(Java.RvalueMemberType var1) throws EX {
      var1.rvalue.accept(this.rvalueTraverser);
      this.traverseType(var1);
   }

   @Override
   public void traverseSimpleType(Java.SimpleType var1) throws EX {
      this.traverseType(var1);
   }

   @Override
   public void traverseAlternateConstructorInvocation(Java.AlternateConstructorInvocation var1) throws EX {
      this.traverseConstructorInvocation(var1);
   }

   @Override
   public void traverseSuperConstructorInvocation(Java.SuperConstructorInvocation var1) throws EX {
      if (var1.qualification != null) {
         var1.qualification.accept(this.rvalueTraverser);
      }

      this.traverseConstructorInvocation(var1);
   }

   @Override
   public void traverseAmbiguousName(Java.AmbiguousName var1) throws EX {
      this.traverseLvalue(var1);
   }

   @Override
   public void traverseArrayAccessExpression(Java.ArrayAccessExpression var1) throws EX {
      var1.lhs.accept(this.rvalueTraverser);
      var1.index.accept(this.atomTraverser);
      this.traverseLvalue(var1);
   }

   @Override
   public void traverseFieldAccess(Java.FieldAccess var1) throws EX {
      var1.lhs.accept(this.atomTraverser);
      this.traverseLvalue(var1);
   }

   @Override
   public void traverseFieldAccessExpression(Java.FieldAccessExpression var1) throws EX {
      var1.lhs.accept(this.atomTraverser);
      this.traverseLvalue(var1);
   }

   @Override
   public void traverseSuperclassFieldAccessExpression(Java.SuperclassFieldAccessExpression var1) throws EX {
      if (var1.qualification != null) {
         var1.qualification.accept(this.atomTraverser);
      }

      this.traverseLvalue(var1);
   }

   @Override
   public void traverseLocalVariableAccess(Java.LocalVariableAccess var1) throws EX {
      this.traverseLvalue(var1);
   }

   @Override
   public void traverseParenthesizedExpression(Java.ParenthesizedExpression var1) throws EX {
      var1.value.accept(this.rvalueTraverser);
      this.traverseLvalue(var1);
   }

   @Override
   public void traverseElementValueArrayInitializer(Java.ElementValueArrayInitializer var1) throws EX {
      for (Java.ElementValue var5 : var1.elementValues) {
         var5.accept(this.elementValueTraverser);
      }

      this.traverseElementValue(var1);
   }

   @Override
   public void traverseElementValue(Java.ElementValue var1) throws EX {
   }

   @Override
   public void traverseSingleElementAnnotation(Java.SingleElementAnnotation var1) throws EX {
      var1.type.accept(this.atomTraverser);
      var1.elementValue.accept(this.elementValueTraverser);
      this.traverseAnnotation(var1);
   }

   @Override
   public void traverseAnnotation(Java.Annotation var1) throws EX {
   }

   @Override
   public void traverseNormalAnnotation(Java.NormalAnnotation var1) throws EX {
      var1.type.accept(this.atomTraverser);

      for (Java.ElementValuePair var5 : var1.elementValuePairs) {
         var5.elementValue.accept(this.elementValueTraverser);
      }

      this.traverseAnnotation(var1);
   }

   @Override
   public void traverseMarkerAnnotation(Java.MarkerAnnotation var1) throws EX {
      var1.type.accept(this.atomTraverser);
      this.traverseAnnotation(var1);
   }

   @Override
   public void traverseClassDeclaration(Java.AbstractClassDeclaration var1) throws EX {
      for (Java.ConstructorDeclarator var3 : var1.constructors) {
         var3.accept(this.typeBodyDeclarationTraverser);
      }

      for (Java.BlockStatement var5 : var1.fieldDeclarationsAndInitializers) {
         var5.accept(this.blockStatementTraverser);
      }

      this.traverseAbstractTypeDeclaration(var1);
   }

   @Override
   public void traverseAbstractTypeDeclaration(Java.AbstractTypeDeclaration var1) throws EX {
      for (Java.Annotation var5 : var1.getAnnotations()) {
         this.traverseAnnotation(var5);
      }

      for (Java.NamedTypeDeclaration var8 : var1.getMemberTypeDeclarations()) {
         var8.accept(this.typeDeclarationTraverser);
      }

      for (Java.MethodDeclarator var9 : var1.getMethodDeclarations()) {
         this.traverseMethodDeclarator(var9);
      }
   }

   @Override
   public void traverseNamedClassDeclaration(Java.NamedClassDeclaration var1) throws EX {
      for (Java.Type var5 : var1.implementedTypes) {
         var5.accept(this.atomTraverser);
      }

      if (var1.extendedType != null) {
         var1.extendedType.accept(this.atomTraverser);
      }

      this.traverseClassDeclaration(var1);
   }

   @Override
   public void traverseInterfaceDeclaration(Java.InterfaceDeclaration var1) throws EX {
      for (Java.TypeBodyDeclaration var3 : var1.constantDeclarations) {
         var3.accept(this.typeBodyDeclarationTraverser);
      }

      for (Java.Type var5 : var1.extendedTypes) {
         var5.accept(this.atomTraverser);
      }

      this.traverseAbstractTypeDeclaration(var1);
   }

   @Override
   public void traverseFunctionDeclarator(Java.FunctionDeclarator var1) throws EX {
      this.traverseFormalParameters(var1.formalParameters);
      if (var1.statements != null) {
         for (Java.BlockStatement var3 : var1.statements) {
            var3.accept(this.blockStatementTraverser);
         }
      }
   }

   @Override
   public void traverseFormalParameters(Java.FunctionDeclarator.FormalParameters var1) throws EX {
      for (Java.FunctionDeclarator.FormalParameter var5 : var1.parameters) {
         this.traverseFormalParameter(var5);
      }
   }

   @Override
   public void traverseFormalParameter(Java.FunctionDeclarator.FormalParameter var1) throws EX {
      var1.type.accept(this.atomTraverser);
   }

   @Override
   public void traverseAbstractTypeBodyDeclaration(Java.AbstractTypeBodyDeclaration var1) throws EX {
      this.traverseLocated(var1);
   }

   @Override
   public void traverseStatement(Java.Statement var1) throws EX {
      this.traverseLocated(var1);
   }

   @Override
   public void traverseBreakableStatement(Java.BreakableStatement var1) throws EX {
      this.traverseStatement(var1);
   }

   @Override
   public void traverseContinuableStatement(Java.ContinuableStatement var1) throws EX {
      this.traverseBreakableStatement(var1);
   }

   @Override
   public void traverseRvalue(Java.Rvalue var1) throws EX {
      this.traverseAtom(var1);
   }

   @Override
   public void traverseBooleanRvalue(Java.BooleanRvalue var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseInvocation(Java.Invocation var1) throws EX {
      for (Java.Rvalue var5 : var1.arguments) {
         var5.accept(this.rvalueTraverser);
      }

      this.traverseRvalue(var1);
   }

   @Override
   public void traverseConstructorInvocation(Java.ConstructorInvocation var1) throws EX {
      for (Java.Rvalue var5 : var1.arguments) {
         var5.accept(this.rvalueTraverser);
      }

      this.traverseAtom(var1);
   }

   @Override
   public void traverseEnumConstant(Java.EnumConstant var1) throws EX {
      for (Java.ConstructorDeclarator var3 : var1.constructors) {
         this.traverseConstructorDeclarator(var3);
      }

      if (var1.arguments != null) {
         for (Java.Rvalue var5 : var1.arguments) {
            this.traverseRvalue(var5);
         }
      }

      this.traverseAbstractTypeDeclaration(var1);
   }

   @Override
   public void traversePackageMemberEnumDeclaration(Java.PackageMemberEnumDeclaration var1) throws EX {
      this.traversePackageMemberClassDeclaration(var1);
   }

   @Override
   public void traverseMemberEnumDeclaration(Java.MemberEnumDeclaration var1) throws EX {
      this.traverseMemberClassDeclaration(var1);
   }

   @Override
   public void traversePackageMemberAnnotationTypeDeclaration(Java.PackageMemberAnnotationTypeDeclaration var1) throws EX {
      this.traversePackageMemberInterfaceDeclaration(var1);
   }

   @Override
   public void traverseMemberAnnotationTypeDeclaration(Java.MemberAnnotationTypeDeclaration var1) throws EX {
      this.traverseMemberInterfaceDeclaration(var1);
   }

   @Override
   public void traverseLvalue(Java.Lvalue var1) throws EX {
      this.traverseRvalue(var1);
   }

   @Override
   public void traverseType(Java.Type var1) throws EX {
      this.traverseAtom(var1);
   }

   @Override
   public void traverseAtom(Java.Atom var1) throws EX {
      this.traverseLocated(var1);
   }

   @Override
   public void traverseLocated(Java.Located var1) throws EX {
   }

   @Override
   public void traverseLocalVariableDeclaratorResource(Java.TryStatement.LocalVariableDeclaratorResource var1) throws EX {
      var1.type.accept(this.atomTraverser);
      Java.ArrayInitializerOrRvalue var2 = var1.variableDeclarator.initializer;
      if (var2 != null) {
         this.traverseArrayInitializerOrRvalue(var2);
      }
   }

   @Override
   public void traverseVariableAccessResource(Java.TryStatement.VariableAccessResource var1) throws EX {
      var1.variableAccess.accept(this.rvalueTraverser);
   }
}
