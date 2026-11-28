package org.codehaus.janino;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.util.iterator.ReverseListIterator;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.AbstractTraverser;

public final class Java {
   private Java() {
   }

   public static String join(Object[] var0, String var1) {
      return join(var0, var1, 0, var0.length);
   }

   public static String join(Object[][] var0, String var1, String var2) {
      String[] var3 = new String[var0.length];

      for (int var4 = 0; var4 < var0.length; var4++) {
         var3[var4] = join(var0[var4], var1);
      }

      return join(var3, var2);
   }

   public static String join(Object[] var0, String var1, int var2, int var3) {
      if (var2 >= var3) {
         return "";
      }

      StringBuilder var4 = new StringBuilder(var0[var2].toString());
      var2++;

      while (var2 < var3) {
         var4.append(var1);
         var4.append(var0[var2]);
         var2++;
      }

      return var4.toString();
   }

   public static Java.AccessModifier[] accessModifiers(Location var0, String... var1) {
      Java.AccessModifier[] var2 = new Java.AccessModifier[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = new Java.AccessModifier(var1[var3], var0);
      }

      return var2;
   }

   private static boolean hasAccessModifier(Java.Modifier[] var0, String... var1) {
      for (String var5 : var1) {
         for (Java.Modifier var9 : var0) {
            if (var9 instanceof Java.AccessModifier && var5.equals(((Java.AccessModifier)var9).keyword)) {
               return true;
            }
         }
      }

      return false;
   }

   private static Java.Annotation[] getAnnotations(Java.Modifier[] var0) {
      int var1 = 0;

      for (Java.Modifier var5 : var0) {
         if (var5 instanceof Java.Annotation) {
            var1++;
         }
      }

      Java.Annotation[] var8 = new Java.Annotation[var1];
      var1 = 0;

      for (Java.Modifier var6 : var0) {
         if (var6 instanceof Java.Annotation) {
            var8[var1++] = (Java.Annotation)var6;
         }
      }

      return var8;
   }

   private static Access modifiers2Access(Java.Modifier[] var0) {
      if (hasAccessModifier(var0, "private")) {
         return Access.PRIVATE;
      } else if (hasAccessModifier(var0, "protected")) {
         return Access.PROTECTED;
      } else {
         return hasAccessModifier(var0, "public") ? Access.PUBLIC : Access.DEFAULT;
      }
   }

   private static String toString(Java.Modifier[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (Java.Modifier var5 : var0) {
         var1.append(var5).append(' ');
      }

      return var1.toString();
   }

   public abstract static class AbstractAnnotation implements Java.Annotation {
      public final Java.Type type;

      public AbstractAnnotation(Java.Type var1) {
         this.type = var1;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         this.type.setEnclosingScope(var1);
      }

      @Override
      public Location getLocation() {
         return this.type.getLocation();
      }

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.ElementValueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAnnotation(this);
      }

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.ModifierVisitor<R, EX> var1) throws EX {
         return this.accept(var1);
      }

      @Override
      public void throwCompileException(String var1) throws CompileException {
         throw new CompileException(var1, this.getLocation());
      }
   }

   public abstract static class AbstractClassDeclaration extends Java.AbstractTypeDeclaration implements Java.ClassDeclaration {
      public final List<Java.ConstructorDeclarator> constructors = new ArrayList<>();
      public final List<Java.FieldDeclarationOrInitializer> fieldDeclarationsAndInitializers = new ArrayList<>();
      final SortedMap<String, IClass.IField> syntheticFields = new TreeMap<>();

      public AbstractClassDeclaration(Location var1, Java.Modifier[] var2, @Nullable Java.TypeParameter[] var3) {
         super(var1, var2, var3);
      }

      public void addConstructor(Java.ConstructorDeclarator var1) {
         this.constructors.add(var1);
         var1.setDeclaringType(this);
      }

      public void addFieldDeclaration(Java.FieldDeclaration var1) {
         this.addFieldDeclarationOrInitializer(var1);
      }

      public void addInitializer(Java.Initializer var1) {
         this.addFieldDeclarationOrInitializer(var1);
      }

      public void addFieldDeclarationOrInitializer(Java.FieldDeclarationOrInitializer var1) {
         this.fieldDeclarationsAndInitializers.add(var1);
         var1.setDeclaringType(this);
         if (this.resolvedType != null) {
            this.resolvedType.clearIFieldCaches();
         }
      }

      public void defineSyntheticField(IClass.IField var1) throws CompileException {
         if (!(this instanceof Java.InnerClassDeclaration)) {
            throw new InternalCompilerException();
         }

         IClass.IField var2 = this.syntheticFields.get(var1.getName());
         if (var2 != null) {
            if (var1.getType() != var2.getType()) {
               throw new InternalCompilerException();
            }
         } else {
            this.syntheticFields.put(var1.getName(), var1);
         }
      }

      @Override
      public List<Java.FieldDeclarationOrInitializer> getVariableDeclaratorsAndInitializers() {
         return this.fieldDeclarationsAndInitializers;
      }

      Java.ConstructorDeclarator[] getConstructors() {
         if (this.constructors.isEmpty()) {
            Java.ConstructorDeclarator var1 = new Java.ConstructorDeclarator(
               this.getLocation(),
               null,
               Java.accessModifiers(this.getLocation(), "public"),
               new Java.FunctionDeclarator.FormalParameters(this.getLocation()),
               new Java.Type[0],
               null,
               Collections.emptyList()
            );
            var1.setDeclaringType(this);
            return new Java.ConstructorDeclarator[]{var1};
         } else {
            return this.constructors.toArray(new Java.ConstructorDeclarator[this.constructors.size()]);
         }
      }

      @Override
      public SortedMap<String, IClass.IField> getSyntheticFields() {
         return this.syntheticFields;
      }
   }

   public abstract static class AbstractCompilationUnit implements Java.Scope {
      @Nullable
      public final String fileName;
      public final Java.AbstractCompilationUnit.ImportDeclaration[] importDeclarations;

      public AbstractCompilationUnit(@Nullable String var1, Java.AbstractCompilationUnit.ImportDeclaration[] var2) {
         this.fileName = var1;
         this.importDeclarations = var2;
      }

      @Override
      public Java.Scope getEnclosingScope() {
         throw new InternalCompilerException("A compilation unit has no enclosing scope");
      }

      @Nullable
      public abstract <R, EX extends Throwable> R accept(Visitor.AbstractCompilationUnitVisitor<R, EX> var1) throws EX;

      public abstract static class ImportDeclaration extends Java.Located {
         public ImportDeclaration(Location var1) {
            super(var1);
         }

         @Nullable
         public abstract <R, EX extends Throwable> R accept(Visitor.ImportVisitor<R, EX> var1) throws EX;
      }

      public static class SingleStaticImportDeclaration extends Java.AbstractCompilationUnit.ImportDeclaration {
         public final String[] identifiers;

         public SingleStaticImportDeclaration(Location var1, String[] var2) {
            super(var1);
            this.identifiers = var2;
         }

         @Nullable
         @Override
         public final <R, EX extends Throwable> R accept(Visitor.ImportVisitor<R, EX> var1) throws EX {
            return (R)var1.visitSingleStaticImportDeclaration(this);
         }

         @Override
         public String toString() {
            return "import static " + Java.join(this.identifiers, ".") + ";";
         }
      }

      public static class SingleTypeImportDeclaration extends Java.AbstractCompilationUnit.ImportDeclaration {
         public final String[] identifiers;

         public SingleTypeImportDeclaration(Location var1, String[] var2) {
            super(var1);
            this.identifiers = var2;
         }

         @Nullable
         @Override
         public final <R, EX extends Throwable> R accept(Visitor.ImportVisitor<R, EX> var1) throws EX {
            return (R)var1.visitSingleTypeImportDeclaration(this);
         }

         @Override
         public String toString() {
            return "import " + Java.join(this.identifiers, ".") + ';';
         }
      }

      public static class StaticImportOnDemandDeclaration extends Java.AbstractCompilationUnit.ImportDeclaration {
         public final String[] identifiers;

         public StaticImportOnDemandDeclaration(Location var1, String[] var2) {
            super(var1);
            this.identifiers = var2;
         }

         @Nullable
         @Override
         public final <R, EX extends Throwable> R accept(Visitor.ImportVisitor<R, EX> var1) throws EX {
            return (R)var1.visitStaticImportOnDemandDeclaration(this);
         }

         @Override
         public String toString() {
            return "import static " + Java.join(this.identifiers, ".") + ".*;";
         }
      }

      public static class TypeImportOnDemandDeclaration extends Java.AbstractCompilationUnit.ImportDeclaration {
         public final String[] identifiers;

         public TypeImportOnDemandDeclaration(Location var1, String[] var2) {
            super(var1);
            this.identifiers = var2;
         }

         @Nullable
         @Override
         public final <R, EX extends Throwable> R accept(Visitor.ImportVisitor<R, EX> var1) throws EX {
            return (R)var1.visitTypeImportOnDemandDeclaration(this);
         }

         @Override
         public String toString() {
            return "import " + Java.join(this.identifiers, ".") + ".*;";
         }
      }
   }

   public abstract static class AbstractTypeBodyDeclaration extends Java.Located implements Java.TypeBodyDeclaration {
      @Nullable
      private Java.TypeDeclaration declaringType;
      public final Java.Modifier[] modifiers;

      protected AbstractTypeBodyDeclaration(Location var1, Java.Modifier[] var2) {
         super(var1);
         this.modifiers = var2;
      }

      @Override
      public void setDeclaringType(Java.TypeDeclaration var1) {
         if (this.declaringType != null) {
            throw new InternalCompilerException(
               "Declaring type for type body declaration \"" + this.toString() + "\"at " + this.getLocation() + " is already set"
            );
         }

         this.declaringType = var1;
      }

      @Override
      public Java.TypeDeclaration getDeclaringType() {
         assert this.declaringType != null;
         return this.declaringType;
      }

      @Override
      public Java.Modifier[] getModifiers() {
         return this.modifiers;
      }

      public Java.Annotation[] getAnnotations() {
         return Java.getAnnotations(this.modifiers);
      }

      public void setEnclosingScope(Java.Scope var1) {
         if (!(var1 instanceof Java.MethodDeclarator) || !"<clinit>".equals(((Java.MethodDeclarator)var1).name)) {
            assert this.declaringType == null;
            this.declaringType = (Java.TypeDeclaration)var1;
         }
      }

      @Override
      public Java.Scope getEnclosingScope() {
         assert this.declaringType != null;
         return this.declaringType;
      }
   }

   public abstract static class AbstractTypeDeclaration implements Java.TypeDeclaration {
      private final Location location;
      private final Java.Modifier[] modifiers;
      @Nullable
      private final Java.TypeParameter[] typeParameters;
      private final List<Java.MethodDeclarator> declaredMethods = new ArrayList<>();
      private final List<Java.MemberTypeDeclaration> declaredClassesAndInterfaces = new ArrayList<>();
      @Nullable
      private Java.Scope enclosingScope;
      @Nullable
      IClass resolvedType;
      public int anonymousClassCount;
      public int localClassCount;

      public AbstractTypeDeclaration(Location var1, Java.Modifier[] var2, @Nullable Java.TypeParameter[] var3) {
         this.location = var1;
         this.modifiers = var2;
         this.typeParameters = var3;
      }

      public void setEnclosingScope(Java.Scope var1) {
         if (this.enclosingScope != null && var1 != this.enclosingScope) {
            throw new InternalCompilerException("Enclosing scope is already set for type declaration \"" + this.toString() + "\" at " + this.getLocation());
         }

         this.enclosingScope = var1;

         for (Java.Modifier var5 : this.modifiers) {
            if (var5 instanceof Java.Annotation) {
               ((Java.Annotation)var5).setEnclosingScope(var1);
            }
         }

         if (this.typeParameters != null) {
            for (Java.TypeParameter var13 : this.typeParameters) {
               if (var13.bound != null) {
                  for (Java.ReferenceType var9 : var13.bound) {
                     var9.setEnclosingScope(var1);
                  }
               }
            }
         }
      }

      public Java.Modifier[] getModifiers() {
         return this.modifiers;
      }

      @Override
      public Java.Annotation[] getAnnotations() {
         return Java.getAnnotations(this.modifiers);
      }

      @Nullable
      public Java.TypeParameter[] getOptionalTypeParameters() {
         return this.typeParameters;
      }

      @Override
      public Java.Scope getEnclosingScope() {
         assert this.enclosingScope != null;
         return this.enclosingScope;
      }

      public void invalidateMethodCaches() {
         if (this.resolvedType != null) {
            this.resolvedType.invalidateMethodCaches();
         }
      }

      public void addMemberTypeDeclaration(Java.MemberTypeDeclaration var1) {
         this.declaredClassesAndInterfaces.add(var1);
         var1.setDeclaringType(this);
      }

      public void addDeclaredMethod(Java.MethodDeclarator var1) {
         this.declaredMethods.add(var1);
         var1.setDeclaringType(this);
      }

      @Override
      public Collection<Java.MemberTypeDeclaration> getMemberTypeDeclarations() {
         return this.declaredClassesAndInterfaces;
      }

      @Nullable
      @Override
      public Java.MemberTypeDeclaration getMemberTypeDeclaration(String var1) {
         for (Java.MemberTypeDeclaration var3 : this.declaredClassesAndInterfaces) {
            if (var3.getName().equals(var1)) {
               return var3;
            }
         }

         return null;
      }

      @Nullable
      @Override
      public Java.MethodDeclarator getMethodDeclaration(String var1) {
         for (Java.MethodDeclarator var3 : this.declaredMethods) {
            if (var3.name.equals(var1)) {
               return var3;
            }
         }

         return null;
      }

      @Override
      public List<Java.MethodDeclarator> getMethodDeclarations() {
         return this.declaredMethods;
      }

      @Override
      public String createLocalTypeName(String var1) {
         return this.getClassName() + '$' + ++this.localClassCount + '$' + var1;
      }

      @Override
      public String createAnonymousClassName() {
         return this.getClassName() + '$' + ++this.anonymousClassCount;
      }

      @Override
      public Location getLocation() {
         return this.location;
      }

      @Override
      public void throwCompileException(String var1) throws CompileException {
         throw new CompileException(var1, this.location);
      }

      @Override
      public abstract String toString();
   }

   public static class AccessModifier extends Java.Located implements Java.Modifier {
      public final String keyword;

      public AccessModifier(String var1, Location var2) {
         super(var2);
         this.keyword = var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ModifierVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAccessModifier(this);
      }

      @Override
      public String toString() {
         return this.keyword;
      }
   }

   public static final class AlternateConstructorInvocation extends Java.ConstructorInvocation {
      public AlternateConstructorInvocation(Location var1, Java.Rvalue[] var2) {
         super(var1, var2);
      }

      @Override
      public String toString() {
         return "this()";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ConstructorInvocationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAlternateConstructorInvocation(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAlternateConstructorInvocation(this);
      }
   }

   public static final class AmbiguousName extends Java.Lvalue {
      public final String[] identifiers;
      public final int n;
      @Nullable
      private Java.Type type;
      @Nullable
      Java.Atom reclassified;

      public AmbiguousName(Location var1, String[] var2) {
         this(var1, var2, var2.length);
      }

      public AmbiguousName(Location var1, String[] var2, int var3) {
         super(var1);
         this.identifiers = var2;
         this.n = var3;
      }

      @Override
      public Java.Type toType() {
         if (this.type != null) {
            return this.type;
         }

         String[] var1 = new String[this.n];
         System.arraycopy(this.identifiers, 0, var1, 0, this.n);
         Java.ReferenceType var2 = new Java.ReferenceType(this.getLocation(), new Java.Annotation[0], var1, null);
         Java.Scope var3 = this.getEnclosingScopeOrNull();
         if (var3 != null) {
            var2.setEnclosingScope(var3);
         }

         return this.type = var2;
      }

      @Override
      public String toString() {
         return Java.join(this.identifiers, ".", 0, this.n);
      }

      @Nullable
      @Override
      public Java.Lvalue toLvalue() {
         return this.reclassified != null ? this.reclassified.toLvalue() : this;
      }

      @Nullable
      @Override
      public Java.Rvalue toRvalue() {
         return this.reclassified != null ? this.reclassified.toRvalue() : this;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAmbiguousName(this);
      }
   }

   public interface Annotatable {
      Java.Annotation[] getAnnotations();
   }

   public interface Annotation extends Java.Locatable, Java.ElementValue, Java.Modifier {
      @Nullable
      <R, EX extends Throwable> R accept(Visitor.AnnotationVisitor<R, EX> var1) throws EX;

      @Override
      void setEnclosingScope(Java.Scope var1);

      Java.Type getType();
   }

   public interface AnnotationTypeDeclaration extends Java.NamedTypeDeclaration, Java.DocCommentable {
      Java.Modifier[] getModifiers();
   }

   public static final class AnonymousClassDeclaration extends Java.AbstractClassDeclaration implements Java.InnerClassDeclaration {
      public final Java.Type baseType;
      @Nullable
      private String myName;

      public AnonymousClassDeclaration(Location var1, Java.Type var2) {
         super(var1, Java.accessModifiers(var1, "private", "final"), null);
         (this.baseType = var2).setEnclosingScope(new Java.EnclosingScopeOfTypeDeclaration(this));
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAnonymousClassDeclaration(this);
      }

      @Override
      public String getClassName() {
         if (this.myName != null) {
            return this.myName;
         }

         Java.Scope var1 = this.getEnclosingScope();

         while (!(var1 instanceof Java.TypeDeclaration)) {
            var1 = var1.getEnclosingScope();
         }

         return this.myName = ((Java.TypeDeclaration)var1).createAnonymousClassName();
      }

      @Override
      public String toString() {
         return this.getClassName();
      }
   }

   public static final class ArrayAccessExpression extends Java.Lvalue {
      public final Java.Rvalue lhs;
      public final Java.Rvalue index;

      public ArrayAccessExpression(Location var1, Java.Rvalue var2, Java.Rvalue var3) {
         super(var1);
         this.lhs = var2;
         this.index = var3;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + '[' + this.index + ']';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitArrayAccessExpression(this);
      }
   }

   public static final class ArrayCreationReference extends Java.Rvalue {
      public final Java.ArrayType type;

      public ArrayCreationReference(Location var1, Java.ArrayType var2) {
         super(var1);
         this.type = var2;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitArrayCreationReference(this);
      }

      @Override
      public String toString() {
         return this.type + "::new";
      }
   }

   public static final class ArrayInitializer extends Java.Located implements Java.ArrayInitializerOrRvalue {
      public final Java.ArrayInitializerOrRvalue[] values;

      public ArrayInitializer(Location var1, Java.ArrayInitializerOrRvalue[] var2) {
         super(var1);
         this.values = var2;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         for (Java.ArrayInitializerOrRvalue var5 : this.values) {
            var5.setEnclosingScope(var1);
         }
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ArrayInitializerOrRvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitArrayInitializer(this);
      }

      @Override
      public String toString() {
         return " { (" + this.values.length + " values) }";
      }
   }

   public interface ArrayInitializerOrRvalue extends Java.Locatable {
      void setEnclosingScope(Java.Scope var1);

      @Nullable
      <R, EX extends Throwable> R accept(Visitor.ArrayInitializerOrRvalueVisitor<R, EX> var1) throws EX;
   }

   public static final class ArrayLength extends Java.Rvalue {
      public final Java.Rvalue lhs;

      public ArrayLength(Location var1, Java.Rvalue var2) {
         super(var1);
         this.lhs = var2;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + ".length";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitArrayLength(this);
      }
   }

   public static final class ArrayType extends Java.Type implements Java.TypeArgument {
      public final Java.Type componentType;

      public ArrayType(Java.Type var1) {
         super(var1.getLocation());
         this.componentType = var1;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         super.setEnclosingScope(var1);
         this.componentType.setEnclosingScope(var1);
      }

      @Override
      public String toString() {
         return this.componentType.toString() + "[]";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitType(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeVisitor<R, EX> var1) throws EX {
         return (R)var1.visitArrayType(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeArgumentVisitor<R, EX> var1) throws EX {
         return (R)var1.visitArrayType(this);
      }
   }

   public static final class AssertStatement extends Java.Statement {
      public final Java.Rvalue expression1;
      @Nullable
      public final Java.Rvalue expression2;

      public AssertStatement(Location var1, Java.Rvalue var2, @Nullable Java.Rvalue var3) {
         super(var1);
         this.expression1 = var2;
         this.expression2 = var3;
         this.expression1.setEnclosingScope(this);
         if (this.expression2 != null) {
            this.expression2.setEnclosingScope(this);
         }
      }

      @Override
      public String toString() {
         return this.expression2 == null ? "assert " + this.expression1 + ';' : "assert " + this.expression1 + " : " + this.expression2 + ';';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAssertStatement(this);
      }
   }

   public static final class Assignment extends Java.Rvalue {
      public final Java.Lvalue lhs;
      public final String operator;
      public final Java.Rvalue rhs;

      public Assignment(Location var1, Java.Lvalue var2, String var3, Java.Rvalue var4) {
         super(var1);
         this.lhs = var2;
         this.operator = var3;
         this.rhs = var4;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + ' ' + this.operator + ' ' + this.rhs.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitAssignment(this);
      }
   }

   public abstract static class Atom extends Java.Located {
      public Atom(Location var1) {
         super(var1);
      }

      @Nullable
      public Java.Type toType() {
         return null;
      }

      @Nullable
      public Java.Rvalue toRvalue() {
         return null;
      }

      @Nullable
      public Java.Lvalue toLvalue() {
         return null;
      }

      @Override
      public abstract String toString();

      public final Java.Type toTypeOrCompileException() throws CompileException {
         Java.Type var1 = this.toType();
         if (var1 != null) {
            return var1;
         } else {
            throw new CompileException("Expression \"" + this.toString() + "\" is not a type", this.getLocation());
         }
      }

      public final Java.Rvalue toRvalueOrCompileException() throws CompileException {
         Java.Rvalue var1 = this.toRvalue();
         if (var1 != null) {
            return var1;
         } else {
            throw new CompileException("Expression \"" + this.toString() + "\" is not an rvalue", this.getLocation());
         }
      }

      public final Java.Lvalue toLvalueOrCompileException() throws CompileException {
         Java.Lvalue var1 = this.toLvalue();
         if (var1 != null) {
            return var1;
         } else {
            throw new CompileException("Expression \"" + this.toString() + "\" is not an lvalue", this.getLocation());
         }
      }

      @Nullable
      public abstract <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX;
   }

   public static final class BinaryOperation extends Java.BooleanRvalue {
      public final Java.Rvalue lhs;
      public final String operator;
      public final Java.Rvalue rhs;

      public BinaryOperation(Location var1, Java.Rvalue var2, String var3, Java.Rvalue var4) {
         super(var1);
         this.lhs = var2;
         this.operator = var3;
         this.rhs = var4;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + ' ' + this.operator + ' ' + this.rhs.toString();
      }

      public Iterator<Java.Rvalue> unrollLeftAssociation() {
         ArrayList var1 = new ArrayList();
         Java.BinaryOperation var2 = this;

         while (true) {
            var1.add(var2.rhs);
            Java.Rvalue var3 = var2.lhs;
            if (!(var3 instanceof Java.BinaryOperation) || ((Java.BinaryOperation)var3).operator != this.operator) {
               var1.add(var3);
               return new ReverseListIterator<>(var1.listIterator(var1.size()));
            }

            var2 = (Java.BinaryOperation)var3;
         }
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitBinaryOperation(this);
      }
   }

   public static final class Block extends Java.Statement {
      public final List<Java.BlockStatement> statements = new ArrayList<>();

      public Block(Location var1) {
         super(var1);
      }

      public void addStatement(Java.BlockStatement var1) {
         this.statements.add(var1);
         var1.setEnclosingScope(this);
      }

      public void addStatements(List<? extends Java.BlockStatement> var1) {
         this.statements.addAll(var1);

         for (Java.BlockStatement var3 : var1) {
            var3.setEnclosingScope(this);
         }
      }

      public Java.BlockStatement[] getStatements() {
         return this.statements.toArray(new Java.BlockStatement[this.statements.size()]);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitBlock(this);
      }

      @Override
      public String toString() {
         return "{ ... }";
      }
   }

   public static class BlockLambdaBody implements Java.LambdaBody {
      public final Java.Block block;

      public BlockLambdaBody(Java.Block var1) {
         this.block = var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LambdaBodyVisitor<R, EX> var1) throws EX {
         return (R)var1.visitBlockLambdaBody(this);
      }
   }

   public interface BlockStatement extends Java.Locatable, Java.Scope {
      void setEnclosingScope(Java.Scope var1);

      @Override
      Java.Scope getEnclosingScope();

      @Nullable
      <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX;

      @Nullable
      Java.LocalVariable findLocalVariable(String var1);
   }

   public static final class BooleanLiteral extends Java.Literal {
      public BooleanLiteral(Location var1, String var2) {
         super(var1, var2);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitBooleanLiteral(this);
      }
   }

   public abstract static class BooleanRvalue extends Java.Rvalue {
      protected BooleanRvalue(Location var1) {
         super(var1);
      }
   }

   public static final class BreakStatement extends Java.Statement {
      @Nullable
      public final String label;

      public BreakStatement(Location var1, @Nullable String var2) {
         super(var1);
         this.label = var2;
      }

      @Override
      public String toString() {
         return this.label == null ? "break;" : "break " + this.label + ';';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitBreakStatement(this);
      }
   }

   public abstract static class BreakableStatement extends Java.Statement {
      @Nullable
      CodeContext.Offset whereToBreak;

      protected BreakableStatement(Location var1) {
         super(var1);
      }
   }

   public static final class Cast extends Java.Rvalue {
      public final Java.Type targetType;
      public final Java.Rvalue value;

      public Cast(Location var1, Java.Type var2, Java.Rvalue var3) {
         super(var1);
         this.targetType = var2;
         this.value = var3;
      }

      @Override
      public String toString() {
         return '(' + this.targetType.toString() + ") " + this.value.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitCast(this);
      }
   }

   public static class CatchClause extends Java.Located implements Java.Scope {
      public final Java.CatchParameter catchParameter;
      public final Java.BlockStatement body;
      @Nullable
      private Java.TryStatement enclosingTryStatement;
      public boolean reachable;

      public CatchClause(Location var1, Java.CatchParameter var2, Java.BlockStatement var3) {
         super(var1);
         (this.catchParameter = var2).setEnclosingScope(this);
         (this.body = var3).setEnclosingScope(this);
      }

      public void setEnclosingTryStatement(Java.TryStatement var1) {
         if (this.enclosingTryStatement != null && var1 != this.enclosingTryStatement) {
            throw new InternalCompilerException("Enclosing TRY statement already set for catch clause " + this.toString() + " at " + this.getLocation());
         }

         this.enclosingTryStatement = var1;
      }

      @Override
      public Java.Scope getEnclosingScope() {
         assert this.enclosingTryStatement != null;
         return this.enclosingTryStatement;
      }

      @Override
      public String toString() {
         return "catch (" + this.catchParameter + ") " + this.body;
      }
   }

   public static final class CatchParameter extends Java.Located {
      public final boolean finaL;
      public final Java.Type[] types;
      public final String name;
      @Nullable
      public Java.LocalVariable localVariable;

      public CatchParameter(Location var1, boolean var2, Java.Type[] var3, String var4) {
         super(var1);
         this.finaL = var2;
         this.types = var3;
         this.name = var4;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.finaL) {
            var1.append("final ");
         }

         var1.append(this.types[0]);

         for (int var2 = 1; var2 < this.types.length; var2++) {
            var1.append(" | ").append(this.types[var2]);
         }

         return var1.append(" ").append(this.name).toString();
      }

      public void setEnclosingScope(Java.Scope var1) {
         for (Java.Type var5 : this.types) {
            var5.setEnclosingScope(var1);
         }
      }
   }

   public static final class CharacterLiteral extends Java.Literal {
      public CharacterLiteral(Location var1, String var2) {
         super(var1, var2);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitCharacterLiteral(this);
      }
   }

   public interface ClassDeclaration extends Java.TypeDeclaration {
      List<Java.FieldDeclarationOrInitializer> getVariableDeclaratorsAndInitializers();

      SortedMap<String, IClass.IField> getSyntheticFields();
   }

   public static final class ClassInstanceCreationReference extends Java.Rvalue {
      public final Java.Type type;
      @Nullable
      public final Java.TypeArgument[] typeArguments;

      public ClassInstanceCreationReference(Location var1, Java.Type var2, @Nullable Java.TypeArgument[] var3) {
         super(var1);
         this.type = var2;
         this.typeArguments = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitInstanceCreationReference(this);
      }

      @Override
      public String toString() {
         return this.type + "::" + (this.typeArguments != null ? this.typeArguments : "") + "new";
      }
   }

   public static final class ClassLiteral extends Java.Rvalue {
      public final Java.Type type;

      public ClassLiteral(Location var1, Java.Type var2) {
         super(var1);
         this.type = var2;
      }

      @Override
      public String toString() {
         return this.type.toString() + ".class";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitClassLiteral(this);
      }
   }

   public static final class CompilationUnit extends Java.AbstractCompilationUnit {
      @Nullable
      public Java.PackageDeclaration packageDeclaration;
      public final List<Java.PackageMemberTypeDeclaration> packageMemberTypeDeclarations = new ArrayList<>();

      public CompilationUnit(@Nullable String var1) {
         this(var1, new Java.AbstractCompilationUnit.ImportDeclaration[0]);
      }

      public CompilationUnit(@Nullable String var1, Java.AbstractCompilationUnit.ImportDeclaration[] var2) {
         super(var1, var2);
      }

      public void setPackageDeclaration(@Nullable Java.PackageDeclaration var1) {
         this.packageDeclaration = var1;
      }

      public void addPackageMemberTypeDeclaration(Java.PackageMemberTypeDeclaration var1) {
         this.packageMemberTypeDeclarations.add(var1);
         var1.setDeclaringCompilationUnit(this);
      }

      public Java.PackageMemberTypeDeclaration[] getPackageMemberTypeDeclarations() {
         return this.packageMemberTypeDeclarations.toArray(new Java.PackageMemberTypeDeclaration[this.packageMemberTypeDeclarations.size()]);
      }

      @Nullable
      public Java.PackageMemberTypeDeclaration getPackageMemberTypeDeclaration(String var1) {
         for (Java.PackageMemberTypeDeclaration var3 : this.packageMemberTypeDeclarations) {
            if (var3.getName().equals(var1)) {
               return var3;
            }
         }

         return null;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AbstractCompilationUnitVisitor<R, EX> var1) throws EX {
         return (R)var1.visitCompilationUnit(this);
      }
   }

   public static final class ConditionalExpression extends Java.Rvalue {
      public final Java.Rvalue lhs;
      public final Java.Rvalue mhs;
      public final Java.Rvalue rhs;

      public ConditionalExpression(Location var1, Java.Rvalue var2, Java.Rvalue var3, Java.Rvalue var4) {
         super(var1);
         this.lhs = var2;
         this.mhs = var3;
         this.rhs = var4;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + " ? " + this.mhs.toString() + " : " + this.rhs.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitConditionalExpression(this);
      }
   }

   public static final class ConstructorDeclarator extends Java.FunctionDeclarator {
      @Nullable
      IClass.IConstructor iConstructor;
      @Nullable
      public final Java.ConstructorInvocation constructorInvocation;
      final Map<String, Java.LocalVariable> syntheticParameters = new HashMap<>();

      public ConstructorDeclarator(
         Location var1,
         @Nullable String var2,
         Java.Modifier[] var3,
         Java.FunctionDeclarator.FormalParameters var4,
         Java.Type[] var5,
         @Nullable Java.ConstructorInvocation var6,
         List<? extends Java.BlockStatement> var7
      ) {
         super(var1, var2, var3, new Java.PrimitiveType(var1, Java.Primitive.VOID), "<init>", var4, var5, var7);
         this.constructorInvocation = var6;
         if (var6 != null) {
            var6.setEnclosingScope(this);
         }
      }

      public Java.AbstractClassDeclaration getDeclaringClass() {
         return (Java.AbstractClassDeclaration)this.getEnclosingScope();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.getDeclaringClass().getClassName()).append('(');
         Java.FunctionDeclarator.FormalParameter[] var2 = this.formalParameters.parameters;

         for (int var3 = 0; var3 < var2.length; var3++) {
            if (var3 > 0) {
               var1.append(", ");
            }

            var1.append(var2[var3].toString(var3 == var2.length - 1 && this.formalParameters.variableArity));
         }

         var1.append(')');
         return var1.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.FunctionDeclaratorVisitor<R, EX> var1) throws EX {
         return (R)var1.visitConstructorDeclarator(this);
      }
   }

   public abstract static class ConstructorInvocation extends Java.Atom implements Java.BlockStatement {
      public final Java.Rvalue[] arguments;
      @Nullable
      private Java.Scope enclosingScope;
      @Nullable
      public Map<String, Java.LocalVariable> localVariables;

      protected ConstructorInvocation(Location var1, Java.Rvalue[] var2) {
         super(var1);
         this.arguments = var2;

         for (Java.Rvalue var6 : var2) {
            var6.setEnclosingScope(this);
         }
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         if (this.enclosingScope != null) {
            throw new InternalCompilerException("Enclosing scope is already set for statement \"" + this.toString() + "\" at " + this.getLocation());
         }

         this.enclosingScope = var1;
      }

      @Override
      public Java.Scope getEnclosingScope() {
         assert this.enclosingScope != null;
         return this.enclosingScope;
      }

      @Nullable
      @Override
      public Java.LocalVariable findLocalVariable(String var1) {
         return this.localVariables != null ? this.localVariables.get(var1) : null;
      }

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitConstructorInvocation(this);
      }

      @Nullable
      public abstract <R, EX extends Throwable> R accept(Visitor.ConstructorInvocationVisitor<R, EX> var1) throws EX;
   }

   public abstract static class ContinuableStatement extends Java.BreakableStatement {
      @Nullable
      protected CodeContext.Offset whereToContinue;
      public final Java.BlockStatement body;

      protected ContinuableStatement(Location var1, Java.BlockStatement var2) {
         super(var1);
         (this.body = var2).setEnclosingScope(this);
      }
   }

   public static final class ContinueStatement extends Java.Statement {
      @Nullable
      public final String label;

      public ContinueStatement(Location var1, @Nullable String var2) {
         super(var1);
         this.label = var2;
      }

      @Override
      public String toString() {
         return this.label == null ? "continue;" : "continue " + this.label + ';';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitContinueStatement(this);
      }
   }

   public static final class Crement extends Java.Rvalue {
      public final boolean pre;
      public final String operator;
      public final Java.Lvalue operand;

      public Crement(Location var1, String var2, Java.Lvalue var3) {
         super(var1);
         this.pre = true;
         this.operator = var2;
         this.operand = var3;
      }

      public Crement(Location var1, Java.Lvalue var2, String var3) {
         super(var1);
         this.pre = false;
         this.operator = var3;
         this.operand = var2;
      }

      @Override
      public String toString() {
         return this.pre ? this.operator + this.operand : this.operand + this.operator;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitCrement(this);
      }
   }

   public static final class DoStatement extends Java.ContinuableStatement {
      public final Java.Rvalue condition;

      public DoStatement(Location var1, Java.BlockStatement var2, Java.Rvalue var3) {
         super(var1, var2);
         (this.condition = var3).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return "do " + this.body + " while(" + this.condition + ");";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitDoStatement(this);
      }
   }

   public interface DocCommentable {
      @Nullable
      String getDocComment();

      boolean hasDeprecatedDocTag();
   }

   public interface ElementValue extends Java.Locatable {
      @Nullable
      <R, EX extends Throwable> R accept(Visitor.ElementValueVisitor<R, EX> var1) throws EX;

      void setEnclosingScope(Java.Scope var1);
   }

   public static final class ElementValueArrayInitializer extends Java.Located implements Java.ElementValue {
      public final Java.ElementValue[] elementValues;

      public ElementValueArrayInitializer(Java.ElementValue[] var1, Location var2) {
         super(var2);
         this.elementValues = var1;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         for (Java.ElementValue var5 : this.elementValues) {
            var5.setEnclosingScope(var1);
         }
      }

      @Override
      public String toString() {
         switch (this.elementValues.length) {
            case 0:
               return "{}";
            case 1:
               return "{ " + this.elementValues[0] + " }";
            default:
               return "{ " + this.elementValues[0] + ", ... }";
         }
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ElementValueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitElementValueArrayInitializer(this);
      }
   }

   public static class ElementValuePair {
      public final String identifier;
      public final Java.ElementValue elementValue;

      public ElementValuePair(String var1, Java.ElementValue var2) {
         this.identifier = var1;
         this.elementValue = var2;
      }

      @Override
      public String toString() {
         return this.identifier + " = " + this.elementValue;
      }
   }

   public static final class EmptyStatement extends Java.Statement {
      public EmptyStatement(Location var1) {
         super(var1);
      }

      @Override
      public String toString() {
         return ";";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitEmptyStatement(this);
      }
   }

   public static final class EnclosingScopeOfTypeDeclaration implements Java.Scope {
      public final Java.TypeDeclaration typeDeclaration;

      public EnclosingScopeOfTypeDeclaration(Java.TypeDeclaration var1) {
         this.typeDeclaration = var1;
      }

      @Override
      public Java.Scope getEnclosingScope() {
         return this.typeDeclaration.getEnclosingScope();
      }
   }

   public static final class EnumConstant extends Java.AbstractClassDeclaration implements Java.DocCommentable {
      @Nullable
      public final String docComment;
      public final String name;
      @Nullable
      public final Java.Rvalue[] arguments;

      public EnumConstant(Location var1, @Nullable String var2, Java.Modifier[] var3, String var4, @Nullable Java.Rvalue[] var5) {
         super(var1, var3, null);
         this.docComment = var2;
         this.name = var4;
         this.arguments = var5;
      }

      @Override
      public String getClassName() {
         return this.name;
      }

      @Nullable
      @Override
      public String getDocComment() {
         return this.docComment;
      }

      @Override
      public boolean hasDeprecatedDocTag() {
         return this.docComment != null && this.docComment.indexOf("@deprecated") != -1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitEnumConstant(this);
      }

      @Override
      public String toString() {
         return "enum " + this.name + " { ... }";
      }
   }

   public interface EnumDeclaration extends Java.ClassDeclaration, Java.NamedTypeDeclaration, Java.DocCommentable {
      Java.Modifier[] getModifiers();

      @Override
      String getName();

      Java.Type[] getImplementedTypes();

      List<Java.EnumConstant> getConstants();

      void addConstant(Java.EnumConstant var1);
   }

   public static final class ExportsModuleDirective extends Java.Located implements Java.ModuleDirective {
      public final String[] packageName;
      @Nullable
      public final String[][] toModuleNames;

      protected ExportsModuleDirective(Location var1, String[] var2, @Nullable String[][] var3) {
         super(var1);
         this.packageName = var2;
         this.toModuleNames = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ModuleDirectiveVisitor<R, EX> var1) throws EX {
         return (R)var1.visitExportsModuleDirective(this);
      }
   }

   public static class ExpressionLambdaBody implements Java.LambdaBody {
      public final Java.Rvalue expression;

      public ExpressionLambdaBody(Java.Rvalue var1) {
         this.expression = var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LambdaBodyVisitor<R, EX> var1) throws EX {
         return (R)var1.visitExpressionLambdaBody(this);
      }
   }

   public static final class ExpressionStatement extends Java.Statement {
      public final Java.Rvalue rvalue;

      public ExpressionStatement(Java.Rvalue var1) throws CompileException {
         super(var1.getLocation());
         if (!(var1 instanceof Java.Assignment)
            && !(var1 instanceof Java.Crement)
            && !(var1 instanceof Java.MethodInvocation)
            && !(var1 instanceof Java.SuperclassMethodInvocation)
            && !(var1 instanceof Java.NewClassInstance)
            && !(var1 instanceof Java.NewAnonymousClassInstance)) {
            String var2 = var1.getClass().getName();
            var2 = var2.substring(var2.lastIndexOf(46) + 1);
            this.throwCompileException(
               var2
                  + " is not allowed as an expression statement. Expressions statements must be one of assignments, method invocations, or object allocations."
            );
         }

         (this.rvalue = var1).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return this.rvalue.toString() + ';';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitExpressionStatement(this);
      }
   }

   public static final class FieldAccess extends Java.Lvalue {
      public final Java.Atom lhs;
      public final IClass.IField field;

      public FieldAccess(Location var1, Java.Atom var2, IClass.IField var3) {
         super(var1);
         this.lhs = var2;
         this.field = var3;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + '.' + this.field.getName();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFieldAccess(this);
      }
   }

   public static final class FieldAccessExpression extends Java.Lvalue {
      public final Java.Atom lhs;
      public final String fieldName;
      @Nullable
      Java.Rvalue value;

      public FieldAccessExpression(Location var1, Java.Atom var2, String var3) {
         super(var1);
         this.lhs = var2;
         this.fieldName = var3;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + '.' + this.fieldName;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFieldAccessExpression(this);
      }
   }

   public static final class FieldDeclaration extends Java.Statement implements Java.Annotatable, Java.DocCommentable, Java.FieldDeclarationOrInitializer {
      @Nullable
      private final String docComment;
      public final Java.Modifier[] modifiers;
      public final Java.Type type;
      public final Java.VariableDeclarator[] variableDeclarators;

      public FieldDeclaration(Location var1, @Nullable String var2, Java.Modifier[] var3, Java.Type var4, Java.VariableDeclarator[] var5) {
         super(var1);
         this.docComment = var2;
         this.modifiers = var3;
         this.type = var4;
         this.variableDeclarators = var5;
         this.type.setEnclosingScope(this);

         for (Java.VariableDeclarator var9 : var5) {
            var9.setEnclosingScope(this);
         }
      }

      @Override
      public void setDeclaringType(Java.TypeDeclaration var1) {
         this.setEnclosingScope(var1);
      }

      @Override
      public Java.TypeDeclaration getDeclaringType() {
         return (Java.TypeDeclaration)this.getEnclosingScope();
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         super.setEnclosingScope(var1);

         for (Java.Annotation var5 : this.getAnnotations()) {
            var5.setEnclosingScope(var1);
         }
      }

      @Override
      public Java.Modifier[] getModifiers() {
         return this.modifiers;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder().append(Java.toString(this.getModifiers())).append(this.type).append(' ').append(this.variableDeclarators[0]);

         for (int var2 = 1; var2 < this.variableDeclarators.length; var2++) {
            var1.append(", ").append(this.variableDeclarators[var2]);
         }

         return var1.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.FieldDeclarationOrInitializerVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFieldDeclaration(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFieldDeclaration(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFieldDeclaration(this);
      }

      @Nullable
      @Override
      public String getDocComment() {
         return this.docComment;
      }

      @Override
      public boolean hasDeprecatedDocTag() {
         return this.docComment != null && this.docComment.indexOf("@deprecated") != -1;
      }

      public Access getAccess() {
         return Java.modifiers2Access(this.modifiers);
      }

      @Override
      public Java.Annotation[] getAnnotations() {
         return Java.getAnnotations(this.modifiers);
      }

      public boolean isFinal() {
         return Java.hasAccessModifier(this.modifiers, "final");
      }

      public boolean isPrivate() {
         return Java.hasAccessModifier(this.modifiers, "private");
      }

      public boolean isStatic() {
         return Java.hasAccessModifier(this.modifiers, "static");
      }

      public boolean isTransient() {
         return Java.hasAccessModifier(this.modifiers, "transient");
      }

      public boolean isVolatile() {
         return Java.hasAccessModifier(this.modifiers, "volatile");
      }
   }

   public interface FieldDeclarationOrInitializer extends Java.BlockStatement, Java.TypeBodyDeclaration {
      @Nullable
      <R, EX extends Throwable> R accept(Visitor.FieldDeclarationOrInitializerVisitor<R, EX> var1) throws EX;
   }

   public static final class FloatingPointLiteral extends Java.Literal {
      public FloatingPointLiteral(Location var1, String var2) {
         super(var1, var2);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFloatingPointLiteral(this);
      }
   }

   public static final class ForEachStatement extends Java.ContinuableStatement {
      public final Java.FunctionDeclarator.FormalParameter currentElement;
      public final Java.Rvalue expression;

      public ForEachStatement(Location var1, Java.FunctionDeclarator.FormalParameter var2, Java.Rvalue var3, Java.BlockStatement var4) {
         super(var1, var4);
         (this.currentElement = var2).type.setEnclosingScope(this);
         (this.expression = var3).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return "for (... : ...) ...";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitForEachStatement(this);
      }
   }

   public static final class ForStatement extends Java.ContinuableStatement {
      @Nullable
      public final Java.BlockStatement init;
      @Nullable
      public final Java.Rvalue condition;
      @Nullable
      public final Java.Rvalue[] update;

      public ForStatement(Location var1, @Nullable Java.BlockStatement var2, @Nullable Java.Rvalue var3, @Nullable Java.Rvalue[] var4, Java.BlockStatement var5) {
         super(var1, var5);
         this.init = var2;
         if (var2 != null) {
            var2.setEnclosingScope(this);
         }

         this.condition = var3;
         if (var3 != null) {
            var3.setEnclosingScope(this);
         }

         this.update = var4;
         if (var4 != null) {
            for (Java.Rvalue var9 : var4) {
               var9.setEnclosingScope(this);
            }
         }
      }

      @Override
      public String toString() {
         return "for (...; ...; ...) ...";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitForStatement(this);
      }
   }

   public static class FormalLambdaParameters implements Java.LambdaParameters {
      public final Java.FunctionDeclarator.FormalParameters formalParameters;

      public FormalLambdaParameters(Java.FunctionDeclarator.FormalParameters var1) {
         this.formalParameters = var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LambdaParametersVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFormalLambdaParameters(this);
      }

      @Override
      public String toString() {
         return this.formalParameters.toString();
      }
   }

   public abstract static class FunctionDeclarator extends Java.AbstractTypeBodyDeclaration implements Java.Annotatable, Java.DocCommentable {
      @Nullable
      private final String docComment;
      public final Java.Type type;
      public final String name;
      public final Java.FunctionDeclarator.FormalParameters formalParameters;
      public final Java.Type[] thrownExceptions;
      @Nullable
      public final List<? extends Java.BlockStatement> statements;
      @Nullable
      IType returnType;
      @Nullable
      public Map<String, Java.LocalVariable> localVariables;

      public FunctionDeclarator(
         Location var1,
         @Nullable String var2,
         Java.Modifier[] var3,
         Java.Type var4,
         String var5,
         Java.FunctionDeclarator.FormalParameters var6,
         Java.Type[] var7,
         @Nullable List<? extends Java.BlockStatement> var8
      ) {
         super(var1, var3);
         this.docComment = var2;
         this.type = var4;
         this.name = var5;
         this.formalParameters = var6;
         this.thrownExceptions = var7;
         this.statements = var8;
         this.type.setEnclosingScope(this);

         for (Java.FunctionDeclarator.FormalParameter var12 : var6.parameters) {
            var12.type.setEnclosingScope(this);
         }

         for (Java.Type var18 : var7) {
            var18.setEnclosingScope(this);
         }

         if (var8 != null) {
            for (Java.BlockStatement var16 : var8) {
               if (!(var16 instanceof Java.FieldDeclaration)) {
                  var16.setEnclosingScope(this);
               }
            }
         }
      }

      public Access getAccess() {
         return Java.modifiers2Access(this.getModifiers());
      }

      @Override
      public Java.Annotation[] getAnnotations() {
         return Java.getAnnotations(this.getModifiers());
      }

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitFunctionDeclarator(this);
      }

      @Nullable
      public abstract <R, EX extends Throwable> R accept(Visitor.FunctionDeclaratorVisitor<R, EX> var1) throws EX;

      @Override
      public void setDeclaringType(Java.TypeDeclaration var1) {
         super.setDeclaringType(var1);

         for (Java.Annotation var5 : this.getAnnotations()) {
            var5.setEnclosingScope(var1);
         }
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         super.setEnclosingScope(var1);

         for (Java.Annotation var5 : this.getAnnotations()) {
            var5.setEnclosingScope(var1);
         }
      }

      @Override
      public Java.Scope getEnclosingScope() {
         return this.getDeclaringType();
      }

      @Nullable
      @Override
      public String getDocComment() {
         return this.docComment;
      }

      @Override
      public boolean hasDeprecatedDocTag() {
         return this.docComment != null && this.docComment.indexOf("@deprecated") != -1;
      }

      public boolean isStrictfp() {
         return Java.hasAccessModifier(this.getModifiers(), "strictfp");
      }

      public static final class FormalParameter extends Java.Located {
         public final Java.Modifier[] modifiers;
         public final Java.Type type;
         public final String name;
         @Nullable
         public Java.LocalVariable localVariable;

         public FormalParameter(Location var1, Java.Modifier[] var2, Java.Type var3, String var4) {
            super(var1);
            this.modifiers = var2;
            this.type = var3;
            this.name = var4;
         }

         public boolean isFinal() {
            return Java.hasAccessModifier(this.modifiers, "final");
         }

         public String toString(boolean var1) {
            return this.type.toString() + (var1 ? "... " : " ") + this.name;
         }

         @Override
         public String toString() {
            return this.toString(false);
         }
      }

      public static final class FormalParameters extends Java.Located {
         public final Java.FunctionDeclarator.FormalParameter[] parameters;
         public final boolean variableArity;

         public FormalParameters(Location var1) {
            this(var1, new Java.FunctionDeclarator.FormalParameter[0], false);
         }

         public FormalParameters(Location var1, Java.FunctionDeclarator.FormalParameter[] var2, boolean var3) {
            super(var1);
            this.parameters = var2;
            this.variableArity = var3;
         }

         @Override
         public String toString() {
            if (this.parameters.length == 0) {
               return "()";
            }

            StringBuilder var1 = new StringBuilder("(");

            for (int var2 = 0; var2 < this.parameters.length; var2++) {
               if (var2 > 0) {
                  var1.append(", ");
               }

               var1.append(this.parameters[var2].toString(var2 == this.parameters.length - 1 && this.variableArity));
            }

            return var1.append(')').toString();
         }
      }
   }

   public static class IdentifierLambdaParameters implements Java.LambdaParameters {
      public final String identifier;

      public IdentifierLambdaParameters(String var1) {
         this.identifier = var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LambdaParametersVisitor<R, EX> var1) throws EX {
         return (R)var1.visitIdentifierLambdaParameters(this);
      }
   }

   public static final class IfStatement extends Java.Statement {
      public final Java.Rvalue condition;
      public final Java.BlockStatement thenStatement;
      @Nullable
      public final Java.BlockStatement elseStatement;

      public IfStatement(Location var1, Java.Rvalue var2, Java.BlockStatement var3) {
         this(var1, var2, var3, null);
      }

      public IfStatement(Location var1, Java.Rvalue var2, Java.BlockStatement var3, @Nullable Java.BlockStatement var4) {
         super(var1);
         (this.condition = var2).setEnclosingScope(this);
         (this.thenStatement = var3).setEnclosingScope(this);
         this.elseStatement = var4;
         if (var4 != null) {
            var4.setEnclosingScope(this);
         }
      }

      @Override
      public String toString() {
         return this.elseStatement == null ? "if" : "if ... else";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitIfStatement(this);
      }
   }

   public static class InferredLambdaParameters implements Java.LambdaParameters {
      public final String[] names;

      public InferredLambdaParameters(String[] var1) {
         this.names = var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LambdaParametersVisitor<R, EX> var1) throws EX {
         return (R)var1.visitInferredLambdaParameters(this);
      }
   }

   public static final class Initializer extends Java.AbstractTypeBodyDeclaration implements Java.FieldDeclarationOrInitializer {
      public final Java.Block block;

      public Initializer(Location var1, Java.Modifier[] var2, Java.Block var3) {
         super(var1, var2);
         (this.block = var3).setEnclosingScope(this);
      }

      public boolean isStatic() {
         return Java.hasAccessModifier(this.getModifiers(), "static");
      }

      @Override
      public String toString() {
         return Java.toString(this.getModifiers()) + this.block;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.FieldDeclarationOrInitializerVisitor<R, EX> var1) throws EX {
         return (R)var1.visitInitializer(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitInitializer(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitInitializer(this);
      }

      @Nullable
      @Override
      public Java.LocalVariable findLocalVariable(String var1) {
         return this.block.findLocalVariable(var1);
      }
   }

   interface InnerClassDeclaration extends Java.ClassDeclaration {
      void defineSyntheticField(IClass.IField var1) throws CompileException;
   }

   public static final class Instanceof extends Java.Rvalue {
      public final Java.Rvalue lhs;
      public final Java.Type rhs;

      public Instanceof(Location var1, Java.Rvalue var2, Java.Type var3) {
         super(var1);
         this.lhs = var2;
         this.rhs = var3;
      }

      @Override
      public String toString() {
         return this.lhs.toString() + " instanceof " + this.rhs.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitInstanceof(this);
      }
   }

   public static final class IntegerLiteral extends Java.Literal {
      public IntegerLiteral(Location var1, String var2) {
         super(var1, var2);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitIntegerLiteral(this);
      }
   }

   public abstract static class InterfaceDeclaration extends Java.AbstractTypeDeclaration implements Java.NamedTypeDeclaration, Java.DocCommentable {
      @Nullable
      private final String docComment;
      public final String name;
      public final Java.Type[] extendedTypes;
      public final List<Java.FieldDeclaration> constantDeclarations = new ArrayList<>();
      @Nullable
      IType[] interfaces;

      protected InterfaceDeclaration(
         Location var1, @Nullable String var2, Java.Modifier[] var3, String var4, @Nullable Java.TypeParameter[] var5, Java.Type[] var6
      ) {
         super(var1, var3, var5);
         this.docComment = var2;
         this.name = var4;
         this.extendedTypes = var6;

         for (Java.Type var10 : var6) {
            var10.setEnclosingScope(new Java.EnclosingScopeOfTypeDeclaration(this));
         }
      }

      @Override
      public String toString() {
         return this.name;
      }

      public void addConstantDeclaration(Java.FieldDeclaration var1) {
         this.constantDeclarations.add(var1);
         var1.setDeclaringType(this);
         if (this.resolvedType != null) {
            this.resolvedType.clearIFieldCaches();
         }
      }

      @Override
      public String getName() {
         return this.name;
      }

      @Nullable
      @Override
      public String getDocComment() {
         return this.docComment;
      }

      @Override
      public boolean hasDeprecatedDocTag() {
         return this.docComment != null && this.docComment.indexOf("@deprecated") != -1;
      }
   }

   public abstract static class Invocation extends Java.Rvalue {
      public final String methodName;
      public final Java.Rvalue[] arguments;

      protected Invocation(Location var1, String var2, Java.Rvalue[] var3) {
         super(var1);
         this.methodName = var2;
         this.arguments = var3;
      }
   }

   public static final class LabeledStatement extends Java.BreakableStatement {
      public final String label;
      public final Java.Statement body;

      public LabeledStatement(Location var1, String var2, Java.Statement var3) {
         super(var1);
         this.label = var2;
         (this.body = var3).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return this.label + ": " + this.body;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitLabeledStatement(this);
      }
   }

   public interface LambdaBody {
      @Nullable
      <R, EX extends Throwable> R accept(Visitor.LambdaBodyVisitor<R, EX> var1) throws EX;
   }

   public static class LambdaExpression extends Java.Rvalue {
      public final Java.LambdaParameters parameters;
      public final Java.LambdaBody body;

      public LambdaExpression(Location var1, Java.LambdaParameters var2, Java.LambdaBody var3) {
         super(var1);
         this.parameters = var2;
         this.body = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitLambdaExpression(this);
      }

      @Override
      public String toString() {
         return this.parameters + " -> " + this.body;
      }
   }

   public interface LambdaParameters {
      @Nullable
      <R, EX extends Throwable> R accept(Visitor.LambdaParametersVisitor<R, EX> var1) throws EX;
   }

   public abstract static class Literal extends Java.Rvalue {
      public final String value;

      public Literal(Location var1, String var2) {
         super(var1);
         this.value = var2;
      }

      @Override
      public String toString() {
         return this.value;
      }
   }

   public static final class LocalClassDeclaration extends Java.NamedClassDeclaration implements Java.InnerClassDeclaration {
      public LocalClassDeclaration(
         Location var1,
         @Nullable String var2,
         Java.Modifier[] var3,
         String var4,
         @Nullable Java.TypeParameter[] var5,
         @Nullable Java.Type var6,
         Java.Type[] var7
      ) {
         super(var1, var2, var3, var4, var5, var6, var7);
      }

      @Override
      public String getClassName() {
         Java.Scope var1 = this.getEnclosingScope();

         while (!(var1 instanceof Java.TypeDeclaration)) {
            var1 = var1.getEnclosingScope();
         }

         return ((Java.TypeDeclaration)var1).getClassName() + '$' + this.name;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitLocalClassDeclaration(this);
      }
   }

   public static final class LocalClassDeclarationStatement extends Java.Statement {
      public final Java.LocalClassDeclaration lcd;

      public LocalClassDeclarationStatement(Java.LocalClassDeclaration var1) {
         super(var1.getLocation());
         (this.lcd = var1).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return this.lcd.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitLocalClassDeclarationStatement(this);
      }
   }

   public static class LocalVariable {
      public final boolean finaL;
      public final IType type;
      @Nullable
      public Java.LocalVariableSlot slot;

      public LocalVariable(boolean var1, IType var2) {
         this.finaL = var1;
         this.type = var2;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.finaL) {
            var1.append("final ");
         }

         if (this.slot != null) {
            var1.append(this.slot);
         } else {
            var1.append(this.type);
         }

         return var1.toString();
      }

      public void setSlot(Java.LocalVariableSlot var1) {
         this.slot = var1;
      }

      public short getSlotIndex() {
         return this.slot != null ? this.slot.getSlotIndex() : -1;
      }
   }

   public static final class LocalVariableAccess extends Java.Lvalue {
      public final Java.LocalVariable localVariable;

      public LocalVariableAccess(Location var1, Java.LocalVariable var2) {
         super(var1);
         this.localVariable = var2;
      }

      @Override
      public String toString() {
         return this.localVariable.slot != null ? (this.localVariable.slot.name != null ? this.localVariable.slot.name : "unnamed_lv") : "???";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitLocalVariableAccess(this);
      }
   }

   public static final class LocalVariableDeclarationStatement extends Java.Statement {
      public final Java.Modifier[] modifiers;
      public final Java.Type type;
      public final Java.VariableDeclarator[] variableDeclarators;

      public LocalVariableDeclarationStatement(Location var1, Java.Modifier[] var2, Java.Type var3, Java.VariableDeclarator[] var4) {
         super(var1);
         this.modifiers = var2;
         this.type = var3;
         this.variableDeclarators = var4;
         this.type.setEnclosingScope(this);

         for (Java.VariableDeclarator var8 : var4) {
            var8.setEnclosingScope(this);
         }
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitLocalVariableDeclarationStatement(this);
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder().append(Java.toString(this.modifiers)).append(this.type).append(' ').append(this.variableDeclarators[0]);

         for (int var2 = 1; var2 < this.variableDeclarators.length; var2++) {
            var1.append(", ").append(this.variableDeclarators[var2].toString());
         }

         return var1.append(';').toString();
      }

      public boolean isFinal() {
         return Java.hasAccessModifier(this.modifiers, "final");
      }
   }

   public static class LocalVariableSlot {
      private short slotIndex = -1;
      @Nullable
      private String name;
      @Nullable
      private final IType type;
      @Nullable
      private CodeContext.Offset start;
      @Nullable
      private CodeContext.Offset end;

      public LocalVariableSlot(@Nullable String var1, short var2, @Nullable IType var3) {
         this.name = var1;
         this.slotIndex = var2;
         this.type = var3;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("local var(").append(this.name).append(", slot# ").append(this.slotIndex);
         if (this.type != null) {
            var1.append(", ").append(this.type);
         }

         CodeContext.Offset var2 = this.start;
         if (var2 != null) {
            var1.append(", start offset ").append(var2.offset);
         }

         CodeContext.Offset var3 = this.end;
         if (var3 != null) {
            var1.append(", end offset ").append(var3.offset);
         }

         var1.append(")");
         return var1.toString();
      }

      public short getSlotIndex() {
         return this.slotIndex;
      }

      public void setSlotIndex(short var1) {
         this.slotIndex = var1;
      }

      @Nullable
      public String getName() {
         return this.name;
      }

      public void setName(String var1) {
         this.name = var1;
      }

      @Nullable
      public CodeContext.Offset getStart() {
         return this.start;
      }

      public void setStart(CodeContext.Offset var1) {
         assert this.start == null;
         this.start = var1;
      }

      @Nullable
      public CodeContext.Offset getEnd() {
         return this.end;
      }

      public void setEnd(CodeContext.Offset var1) {
         assert this.end == null;
         this.end = var1;
      }

      public IType getType() {
         assert this.type != null;
         return this.type;
      }
   }

   public interface Locatable {
      Location getLocation();

      void throwCompileException(String var1) throws CompileException;
   }

   public abstract static class Located implements Java.Locatable {
      public static final Java.Located NOWHERE = new Java.Located(Location.NOWHERE) {};
      private final Location location;

      protected Located(Location var1) {
         this.location = var1;
      }

      @Override
      public Location getLocation() {
         return this.location;
      }

      @Override
      public void throwCompileException(String var1) throws CompileException {
         throw new CompileException(var1, this.location);
      }
   }

   public abstract static class Lvalue extends Java.Rvalue {
      protected Lvalue(Location var1) {
         super(var1);
      }

      @Nullable
      @Override
      public Java.Lvalue toLvalue() {
         return this;
      }

      @Nullable
      public abstract <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX;

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitLvalue(this);
      }
   }

   public static final class MarkerAnnotation extends Java.AbstractAnnotation {
      public MarkerAnnotation(Java.Type var1) {
         super(var1);
      }

      @Override
      public String toString() {
         return "@" + this.type;
      }

      @Override
      public Java.Type getType() {
         return this.type;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AnnotationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMarkerAnnotation(this);
      }
   }

   public static final class MemberAnnotationTypeDeclaration extends Java.MemberInterfaceDeclaration implements Java.AnnotationTypeDeclaration {
      public MemberAnnotationTypeDeclaration(Location var1, @Nullable String var2, Java.Modifier[] var3, String var4) {
         super(
            var1,
            var2,
            var3,
            var4,
            null,
            new Java.Type[]{new Java.ReferenceType(var1, new Java.Annotation[0], new String[]{"java", "lang", "annotation", "Annotation"}, null)}
         );
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberAnnotationTypeDeclaration(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberAnnotationTypeDeclaration(this);
      }
   }

   public static class MemberClassDeclaration extends Java.NamedClassDeclaration implements Java.MemberTypeDeclaration, Java.InnerClassDeclaration {
      public MemberClassDeclaration(
         Location var1,
         @Nullable String var2,
         Java.Modifier[] var3,
         String var4,
         @Nullable Java.TypeParameter[] var5,
         @Nullable Java.Type var6,
         Java.Type[] var7
      ) {
         super(var1, var2, var3, var4, var5, var6, var7);
      }

      @Override
      public Access getAccess() {
         return Java.modifiers2Access(this.getModifiers());
      }

      @Override
      public void setDeclaringType(Java.TypeDeclaration var1) {
         this.setEnclosingScope(var1);
      }

      @Override
      public Java.TypeDeclaration getDeclaringType() {
         return (Java.TypeDeclaration)this.getEnclosingScope();
      }

      @Override
      public String getClassName() {
         return this.getDeclaringType().getClassName() + '$' + this.getName();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberClassDeclaration(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberClassDeclaration(this);
      }

      public boolean isStatic() {
         return Java.hasAccessModifier(this.getModifiers(), "static");
      }
   }

   public static final class MemberEnumDeclaration extends Java.MemberClassDeclaration implements Java.EnumDeclaration {
      private final List<Java.EnumConstant> constants = new ArrayList<>();

      public MemberEnumDeclaration(Location var1, @Nullable String var2, Java.Modifier[] var3, String var4, Java.Type[] var5) {
         super(var1, var2, var3, var4, null, null, var5);
      }

      @Override
      public Java.Type[] getImplementedTypes() {
         return this.implementedTypes;
      }

      @Override
      public List<Java.EnumConstant> getConstants() {
         return this.constants;
      }

      @Override
      public void addConstant(Java.EnumConstant var1) {
         this.constants.add(var1);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberEnumDeclaration(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberEnumDeclaration(this);
      }
   }

   public static class MemberInterfaceDeclaration extends Java.InterfaceDeclaration implements Java.MemberTypeDeclaration {
      public MemberInterfaceDeclaration(
         Location var1, @Nullable String var2, Java.Modifier[] var3, String var4, @Nullable Java.TypeParameter[] var5, Java.Type[] var6
      ) {
         super(var1, var2, var3, var4, var5, var6);
      }

      @Override
      public Access getAccess() {
         return Java.modifiers2Access(this.getModifiers());
      }

      @Override
      public String getClassName() {
         Java.NamedTypeDeclaration var1 = (Java.NamedTypeDeclaration)this.getEnclosingScope();
         return var1.getClassName() + '$' + this.getName();
      }

      @Override
      public void setDeclaringType(Java.TypeDeclaration var1) {
         this.setEnclosingScope(var1);
      }

      @Override
      public Java.TypeDeclaration getDeclaringType() {
         return (Java.TypeDeclaration)this.getEnclosingScope();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberInterfaceDeclaration(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMemberInterfaceDeclaration(this);
      }
   }

   public interface MemberTypeDeclaration extends Java.NamedTypeDeclaration, Java.TypeBodyDeclaration {
      Access getAccess();
   }

   public static final class MethodDeclarator extends Java.FunctionDeclarator {
      @Nullable
      public final Java.TypeParameter[] typeParameters;
      @Nullable
      public Java.ElementValue defaultValue;
      @Nullable
      IClass.IMethod iMethod;

      public MethodDeclarator(
         Location var1,
         @Nullable String var2,
         Java.Modifier[] var3,
         @Nullable Java.TypeParameter[] var4,
         Java.Type var5,
         String var6,
         Java.FunctionDeclarator.FormalParameters var7,
         Java.Type[] var8,
         @Nullable Java.ElementValue var9,
         @Nullable List<? extends Java.BlockStatement> var10
      ) {
         super(var1, var2, var3, var5, var6, var7, var8, var10);
         this.typeParameters = var4;
         this.defaultValue = var9;
      }

      @Nullable
      Java.TypeParameter[] getOptionalTypeParameters() {
         return this.typeParameters;
      }

      @Override
      public void setDeclaringType(Java.TypeDeclaration var1) {
         super.setDeclaringType(var1);
         if (this.typeParameters != null) {
            for (Java.TypeParameter var5 : this.typeParameters) {
               if (var5.bound != null) {
                  for (Java.ReferenceType var9 : var5.bound) {
                     var9.setEnclosingScope(var1);
                  }
               }
            }
         }
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         super.setEnclosingScope(var1);
         if (this.typeParameters != null) {
            for (Java.TypeParameter var5 : this.typeParameters) {
               if (var5.bound != null) {
                  for (Java.ReferenceType var9 : var5.bound) {
                     var9.setEnclosingScope(var1);
                  }
               }
            }
         }

         for (Java.FunctionDeclarator.FormalParameter var13 : this.formalParameters.parameters) {
            var13.type.setEnclosingScope(var1);
         }
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.name).append('(');
         Java.FunctionDeclarator.FormalParameter[] var2 = this.formalParameters.parameters;

         for (int var3 = 0; var3 < var2.length; var3++) {
            if (var3 > 0) {
               var1.append(", ");
            }

            var1.append(var2[var3].toString(var3 == var2.length - 1 && this.formalParameters.variableArity));
         }

         var1.append(')');
         return var1.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.FunctionDeclaratorVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMethodDeclarator(this);
      }

      public boolean isStatic() {
         return Java.hasAccessModifier(this.getModifiers(), "static");
      }

      public boolean isDefault() {
         return Java.hasAccessModifier(this.getModifiers(), "default");
      }

      public boolean isAbstract() {
         return Java.hasAccessModifier(this.getModifiers(), "abstract");
      }

      public boolean isNative() {
         return Java.hasAccessModifier(this.getModifiers(), "native");
      }

      public boolean isFinal() {
         return Java.hasAccessModifier(this.getModifiers(), "final");
      }

      public boolean isSynchronized() {
         return Java.hasAccessModifier(this.getModifiers(), "synchronized");
      }
   }

   public static final class MethodInvocation extends Java.Invocation {
      @Nullable
      public final Java.Atom target;
      @Nullable
      IClass.IMethod iMethod;

      public MethodInvocation(Location var1, @Nullable Java.Atom var2, String var3, Java.Rvalue[] var4) {
         super(var1, var3, var4);
         this.target = var2;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.target != null) {
            var1.append(this.target.toString()).append('.');
         }

         var1.append(this.methodName).append('(');

         for (int var2 = 0; var2 < this.arguments.length; var2++) {
            if (var2 > 0) {
               var1.append(", ");
            }

            var1.append(this.arguments[var2].toString());
         }

         var1.append(')');
         return var1.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMethodInvocation(this);
      }
   }

   public static final class MethodReference extends Java.Rvalue {
      public final Java.Atom lhs;
      public final String methodName;

      public MethodReference(Location var1, Java.Atom var2, String var3) {
         super(var1);
         this.lhs = var2;
         this.methodName = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitMethodReference(this);
      }

      @Override
      public String toString() {
         return this.lhs + "::" + this.methodName;
      }
   }

   public interface Modifier extends Java.Locatable {
      @Nullable
      <R, EX extends Throwable> R accept(Visitor.ModifierVisitor<R, EX> var1) throws EX;
   }

   @Deprecated
   public static class Modifiers {
   }

   public static final class ModularCompilationUnit extends Java.AbstractCompilationUnit {
      public final Java.ModuleDeclaration moduleDeclaration;

      public ModularCompilationUnit(@Nullable String var1, Java.AbstractCompilationUnit.ImportDeclaration[] var2, Java.ModuleDeclaration var3) {
         super(var1, var2);
         this.moduleDeclaration = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AbstractCompilationUnitVisitor<R, EX> var1) throws EX {
         return (R)var1.visitModularCompilationUnit(this);
      }
   }

   public static final class ModuleDeclaration extends Java.Located {
      public final Java.Modifier[] modifiers;
      public final boolean isOpen;
      public final String[] moduleName;
      public final Java.ModuleDirective[] moduleDirectives;

      public ModuleDeclaration(Location var1, Java.Modifier[] var2, boolean var3, String[] var4, Java.ModuleDirective[] var5) {
         super(var1);
         this.modifiers = var2;
         this.isOpen = var3;
         this.moduleName = var4;
         this.moduleDirectives = var5;
      }
   }

   public interface ModuleDirective {
      @Nullable
      <R, EX extends Throwable> R accept(Visitor.ModuleDirectiveVisitor<R, EX> var1) throws EX;
   }

   public abstract static class NamedClassDeclaration extends Java.AbstractClassDeclaration implements Java.NamedTypeDeclaration, Java.DocCommentable {
      @Nullable
      private final String docComment;
      public final String name;
      @Nullable
      public final Java.Type extendedType;
      public final Java.Type[] implementedTypes;

      public NamedClassDeclaration(
         Location var1,
         @Nullable String var2,
         Java.Modifier[] var3,
         String var4,
         @Nullable Java.TypeParameter[] var5,
         @Nullable Java.Type var6,
         Java.Type[] var7
      ) {
         super(var1, var3, var5);
         this.docComment = var2;
         this.name = var4;
         this.extendedType = var6;
         if (var6 != null) {
            var6.setEnclosingScope(new Java.EnclosingScopeOfTypeDeclaration(this));
         }

         this.implementedTypes = var7;

         for (Java.Type var11 : var7) {
            var11.setEnclosingScope(new Java.EnclosingScopeOfTypeDeclaration(this));
         }
      }

      @Override
      public String toString() {
         return this.name;
      }

      @Override
      public String getName() {
         return this.name;
      }

      @Nullable
      @Override
      public String getDocComment() {
         return this.docComment;
      }

      @Override
      public boolean hasDeprecatedDocTag() {
         return this.docComment != null && this.docComment.indexOf("@deprecated") != -1;
      }

      public boolean isAbstract() {
         return Java.hasAccessModifier(this.getModifiers(), "abstract");
      }

      public boolean isFinal() {
         return Java.hasAccessModifier(this.getModifiers(), "final");
      }

      public boolean isStrictfp() {
         return Java.hasAccessModifier(this.getModifiers(), "strictfp");
      }
   }

   public interface NamedTypeDeclaration extends Java.TypeDeclaration {
      String getName();

      @Nullable
      Java.TypeParameter[] getOptionalTypeParameters();
   }

   public static final class NewAnonymousClassInstance extends Java.Rvalue {
      @Nullable
      public final Java.Rvalue qualification;
      public final Java.AnonymousClassDeclaration anonymousClassDeclaration;
      public final Java.Rvalue[] arguments;

      public NewAnonymousClassInstance(Location var1, @Nullable Java.Rvalue var2, Java.AnonymousClassDeclaration var3, Java.Rvalue[] var4) {
         super(var1);
         this.qualification = var2;
         this.anonymousClassDeclaration = var3;
         this.arguments = var4;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.qualification != null) {
            var1.append(this.qualification.toString()).append('.');
         }

         var1.append("new ").append(this.anonymousClassDeclaration.baseType.toString()).append("() { ... }");
         return var1.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitNewAnonymousClassInstance(this);
      }
   }

   public static final class NewArray extends Java.Rvalue {
      public final Java.Type type;
      public final Java.Rvalue[] dimExprs;
      public final int dims;

      public NewArray(Location var1, Java.Type var2, Java.Rvalue[] var3, int var4) {
         super(var1);
         this.type = var2;
         this.dimExprs = var3;
         this.dims = var4;
      }

      @Override
      public String toString() {
         return "new " + this.type.toString() + "[]...";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitNewArray(this);
      }
   }

   public static final class NewClassInstance extends Java.Rvalue {
      @Nullable
      public final Java.Rvalue qualification;
      @Nullable
      public final Java.Type type;
      public final Java.Rvalue[] arguments;
      @Nullable
      public IType iType;

      public NewClassInstance(Location var1, @Nullable Java.Rvalue var2, Java.Type var3, Java.Rvalue[] var4) {
         super(var1);
         this.qualification = var2;
         this.type = var3;
         this.arguments = var4;
      }

      public NewClassInstance(Location var1, @Nullable Java.Rvalue var2, IType var3, Java.Rvalue[] var4) {
         super(var1);
         this.qualification = var2;
         this.type = null;
         this.arguments = var4;
         this.iType = var3;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.qualification != null) {
            var1.append(this.qualification.toString()).append('.');
         }

         var1.append("new ");
         if (this.type != null) {
            var1.append(this.type.toString());
         } else if (this.iType != null) {
            var1.append(this.iType.toString());
         } else {
            var1.append("???");
         }

         var1.append('(');

         for (int var2 = 0; var2 < this.arguments.length; var2++) {
            if (var2 > 0) {
               var1.append(", ");
            }

            var1.append(this.arguments[var2].toString());
         }

         var1.append(')');
         return var1.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitNewClassInstance(this);
      }
   }

   public static final class NewInitializedArray extends Java.Rvalue {
      @Nullable
      public final Java.ArrayType arrayType;
      public final Java.ArrayInitializer arrayInitializer;
      @Nullable
      public final IClass arrayIClass;

      public NewInitializedArray(Location var1, @Nullable Java.ArrayType var2, Java.ArrayInitializer var3) {
         super(var1);
         this.arrayType = var2;
         this.arrayInitializer = var3;
         this.arrayIClass = null;
      }

      NewInitializedArray(Location var1, IClass var2, Java.ArrayInitializer var3) {
         super(var1);
         this.arrayType = null;
         this.arrayInitializer = var3;
         this.arrayIClass = var2;
      }

      @Override
      public String toString() {
         return "new " + (this.arrayType != null ? this.arrayType.toString() : String.valueOf(this.arrayIClass)) + " { ... }";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitNewInitializedArray(this);
      }
   }

   public static final class NormalAnnotation extends Java.AbstractAnnotation {
      public final Java.ElementValuePair[] elementValuePairs;

      public NormalAnnotation(Java.ReferenceType var1, Java.ElementValuePair[] var2) {
         super(var1);
         this.elementValuePairs = var2;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         super.setEnclosingScope(var1);

         for (Java.ElementValuePair var5 : this.elementValuePairs) {
            var5.elementValue.setEnclosingScope(var1);
         }
      }

      @Override
      public Java.Type getType() {
         return this.type;
      }

      @Override
      public String toString() {
         switch (this.elementValuePairs.length) {
            case 0:
               return "@" + this.type + "()";
            case 1:
               return "@" + this.type + "(" + this.elementValuePairs[0] + ")";
            default:
               return "@" + this.type + "(" + this.elementValuePairs[0] + ", ...)";
         }
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AnnotationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitNormalAnnotation(this);
      }
   }

   public static final class NullLiteral extends Java.Literal {
      public NullLiteral(Location var1) {
         super(var1, "null");
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitNullLiteral(this);
      }
   }

   public static final class OpensModuleDirective extends Java.Located implements Java.ModuleDirective {
      public final String[] packageName;
      @Nullable
      public final String[][] toModuleNames;

      protected OpensModuleDirective(Location var1, String[] var2, @Nullable String[][] var3) {
         super(var1);
         this.packageName = var2;
         this.toModuleNames = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ModuleDirectiveVisitor<R, EX> var1) throws EX {
         return (R)var1.visitOpensModuleDirective(this);
      }
   }

   public static final class Package extends Java.Atom {
      public final String name;

      public Package(Location var1, String var2) {
         super(var1);
         this.name = var2;
      }

      @Override
      public String toString() {
         return this.name;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitPackage(this);
      }
   }

   public static class PackageDeclaration extends Java.Located {
      public final String packageName;

      public PackageDeclaration(Location var1, String var2) {
         super(var1);
         this.packageName = var2;
      }
   }

   public static final class PackageMemberAnnotationTypeDeclaration extends Java.PackageMemberInterfaceDeclaration implements Java.AnnotationTypeDeclaration {
      public PackageMemberAnnotationTypeDeclaration(Location var1, @Nullable String var2, Java.Modifier[] var3, String var4) {
         super(
            var1,
            var2,
            var3,
            var4,
            null,
            new Java.Type[]{new Java.ReferenceType(var1, new Java.Annotation[0], new String[]{"java", "lang", "annotation", "Annotation"}, null)}
         );
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitPackageMemberAnnotationTypeDeclaration(this);
      }
   }

   public static class PackageMemberClassDeclaration extends Java.NamedClassDeclaration implements Java.PackageMemberTypeDeclaration {
      public PackageMemberClassDeclaration(
         Location var1,
         @Nullable String var2,
         Java.Modifier[] var3,
         String var4,
         @Nullable Java.TypeParameter[] var5,
         @Nullable Java.Type var6,
         Java.Type[] var7
      ) {
         super(var1, var2, var3, var4, var5, var6, var7);
      }

      @Override
      public void setDeclaringCompilationUnit(Java.CompilationUnit var1) {
         this.setEnclosingScope(var1);
      }

      @Override
      public Java.CompilationUnit getDeclaringCompilationUnit() {
         return (Java.CompilationUnit)this.getEnclosingScope();
      }

      @Override
      public Access getAccess() {
         return Java.modifiers2Access(this.getModifiers());
      }

      @Override
      public String getClassName() {
         String var1 = this.getName();
         Java.CompilationUnit var2 = (Java.CompilationUnit)this.getEnclosingScope();
         Java.PackageDeclaration var3 = var2.packageDeclaration;
         if (var3 != null) {
            var1 = var3.packageName + '.' + var1;
         }

         return var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitPackageMemberClassDeclaration(this);
      }

      public boolean isStatic() {
         return Java.hasAccessModifier(this.getModifiers(), "static");
      }
   }

   public static final class PackageMemberEnumDeclaration extends Java.PackageMemberClassDeclaration implements Java.EnumDeclaration {
      private final List<Java.EnumConstant> constants = new ArrayList<>();

      public PackageMemberEnumDeclaration(Location var1, @Nullable String var2, Java.Modifier[] var3, String var4, Java.Type[] var5) {
         super(var1, var2, var3, var4, null, null, var5);
      }

      @Override
      public Java.Type[] getImplementedTypes() {
         return this.implementedTypes;
      }

      @Override
      public List<Java.EnumConstant> getConstants() {
         return this.constants;
      }

      @Override
      public void addConstant(Java.EnumConstant var1) {
         this.constants.add(var1);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitPackageMemberEnumDeclaration(this);
      }
   }

   public static class PackageMemberInterfaceDeclaration extends Java.InterfaceDeclaration implements Java.PackageMemberTypeDeclaration {
      public PackageMemberInterfaceDeclaration(
         Location var1, @Nullable String var2, Java.Modifier[] var3, String var4, @Nullable Java.TypeParameter[] var5, Java.Type[] var6
      ) {
         super(var1, var2, var3, var4, var5, var6);
      }

      @Override
      public void setDeclaringCompilationUnit(Java.CompilationUnit var1) {
         this.setEnclosingScope(var1);
      }

      @Override
      public Java.CompilationUnit getDeclaringCompilationUnit() {
         return (Java.CompilationUnit)this.getEnclosingScope();
      }

      @Override
      public Access getAccess() {
         return Java.modifiers2Access(this.getModifiers());
      }

      @Override
      public Java.Annotation[] getAnnotations() {
         return Java.getAnnotations(this.getModifiers());
      }

      public boolean isAbstract() {
         return Java.hasAccessModifier(this.getModifiers(), "abstract");
      }

      public boolean isStatic() {
         return Java.hasAccessModifier(this.getModifiers(), "static");
      }

      public boolean isStrictfp() {
         return Java.hasAccessModifier(this.getModifiers(), "strictfp");
      }

      @Override
      public String getClassName() {
         String var1 = this.getName();
         Java.CompilationUnit var2 = (Java.CompilationUnit)this.getEnclosingScope();
         Java.PackageDeclaration var3 = var2.packageDeclaration;
         if (var3 != null) {
            var1 = var3.packageName + '.' + var1;
         }

         return var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitPackageMemberInterfaceDeclaration(this);
      }
   }

   public interface PackageMemberTypeDeclaration extends Java.NamedTypeDeclaration {
      void setDeclaringCompilationUnit(Java.CompilationUnit var1);

      Java.CompilationUnit getDeclaringCompilationUnit();

      Access getAccess();
   }

   static class Padder extends CodeContext.Inserter implements CodeContext.FixUp {
      Padder(CodeContext var1) {
         Objects.requireNonNull(var1);
         super();
      }

      @Override
      public void fixUp() {
         int var1 = this.offset % 4;
         if (var1 != 0) {
            CodeContext var2 = this.getCodeContext();
            var2.pushInserter(this);
            var2.makeSpace(4 - var1);
            var2.popInserter();
         }
      }
   }

   public static final class ParameterAccess extends Java.Rvalue {
      public final Java.FunctionDeclarator.FormalParameter formalParameter;

      public ParameterAccess(Location var1, Java.FunctionDeclarator.FormalParameter var2) {
         super(var1);
         this.formalParameter = var2;
      }

      @Override
      public String toString() {
         return this.formalParameter.name;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitParameterAccess(this);
      }
   }

   public static final class ParenthesizedExpression extends Java.Lvalue {
      public final Java.Rvalue value;

      public ParenthesizedExpression(Location var1, Java.Rvalue var2) {
         super(var1);
         this.value = var2;
      }

      @Override
      public String toString() {
         return '(' + this.value.toString() + ')';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitParenthesizedExpression(this);
      }
   }

   public enum Primitive {
      VOID,
      BYTE,
      SHORT,
      CHAR,
      INT,
      LONG,
      FLOAT,
      DOUBLE,
      BOOLEAN;

      @Override
      public String toString() {
         return this.name().toLowerCase();
      }
   }

   public static final class PrimitiveType extends Java.Type {
      public final Java.Primitive primitive;

      public PrimitiveType(Location var1, Java.Primitive var2) {
         super(var1);
         this.primitive = var2;
      }

      @Override
      public String toString() {
         return this.primitive.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeVisitor<R, EX> var1) throws EX {
         return (R)var1.visitPrimitiveType(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitType(this);
      }
   }

   public static final class ProvidesModuleDirective extends Java.Located implements Java.ModuleDirective {
      public final String[] typeName;
      public final String[][] withTypeNames;

      protected ProvidesModuleDirective(Location var1, String[] var2, String[][] var3) {
         super(var1);
         this.typeName = var2;
         this.withTypeNames = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ModuleDirectiveVisitor<R, EX> var1) throws EX {
         return (R)var1.visitProvidesModuleDirective(this);
      }
   }

   public static final class QualifiedThisReference extends Java.Rvalue {
      public final Java.Type qualification;
      @Nullable
      Java.AbstractClassDeclaration declaringClass;
      @Nullable
      Java.TypeBodyDeclaration declaringTypeBodyDeclaration;
      @Nullable
      IType targetIType;

      public QualifiedThisReference(Location var1, Java.Type var2) {
         super(var1);
         this.qualification = var2;
      }

      @Override
      public String toString() {
         return this.qualification.toString() + ".this";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitQualifiedThisReference(this);
      }
   }

   public static final class ReferenceType extends Java.Type implements Java.TypeArgument {
      public final Java.Annotation[] annotations;
      public final String[] identifiers;
      @Nullable
      public final Java.TypeArgument[] typeArguments;

      public ReferenceType(Location var1, Java.Annotation[] var2, String[] var3, @Nullable Java.TypeArgument[] var4) {
         super(var1);
         assert var2 != null;
         this.annotations = var2;
         assert var3 != null;
         this.identifiers = var3;
         this.typeArguments = var4;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         super.setEnclosingScope(var1);
         if (this.typeArguments != null) {
            for (Java.TypeArgument var5 : this.typeArguments) {
               var5.setEnclosingScope(var1);
            }
         }
      }

      @Override
      public String toString() {
         String var1 = Java.join(this.annotations, " ");
         if (this.annotations.length >= 1) {
            var1 = var1 + ' ';
         }

         var1 = var1 + Java.join(this.identifiers, ".");
         if (this.typeArguments != null) {
            var1 = var1 + '<' + Java.join(this.typeArguments, ", ") + ">";
         }

         return var1;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitType(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeVisitor<R, EX> var1) throws EX {
         return (R)var1.visitReferenceType(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeArgumentVisitor<R, EX> var1) throws EX {
         return (R)var1.visitReferenceType(this);
      }
   }

   public static final class RequiresModuleDirective extends Java.Located implements Java.ModuleDirective {
      public final Java.Modifier[] requiresModifiers;
      public final String[] moduleName;

      protected RequiresModuleDirective(Location var1, Java.Modifier[] var2, String[] var3) {
         super(var1);
         this.requiresModifiers = var2;
         this.moduleName = var3;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ModuleDirectiveVisitor<R, EX> var1) throws EX {
         return (R)var1.visitRequiresModuleDirective(this);
      }
   }

   public static final class ReturnStatement extends Java.Statement {
      @Nullable
      public final Java.Rvalue returnValue;

      public ReturnStatement(Location var1, @Nullable Java.Rvalue var2) {
         super(var1);
         this.returnValue = var2;
         if (var2 != null) {
            var2.setEnclosingScope(this);
         }
      }

      @Override
      public String toString() {
         return this.returnValue == null ? "return;" : "return " + this.returnValue + ';';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitReturnStatement(this);
      }
   }

   public abstract static class Rvalue extends Java.Atom implements Java.ArrayInitializerOrRvalue, Java.ElementValue {
      @Nullable
      private Java.Scope enclosingScope;
      static final Object CONSTANT_VALUE_UNKNOWN = new Object() {
         @Override
         public String toString() {
            return "CONSTANT_VALUE_UNKNOWN";
         }
      };
      @Nullable
      Object constantValue = CONSTANT_VALUE_UNKNOWN;

      protected Rvalue(Location var1) {
         super(var1);
      }

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.ElementValueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitRvalue(this);
      }

      @Override
      public final void setEnclosingScope(final Java.Scope var1) {
         (new AbstractTraverser<RuntimeException>() {
            @Override
            public void traverseRvalue(Java.Rvalue var1x) {
               if (var1x.enclosingScope != null && var1 != var1x.enclosingScope) {
                  throw new InternalCompilerException("Enclosing block statement for rvalue \"" + var1x + "\" at " + var1x.getLocation() + " is already set");
               }

               var1x.enclosingScope = var1;
               super.traverseRvalue(var1x);
            }

            @Override
            public void traverseAnonymousClassDeclaration(Java.AnonymousClassDeclaration var1x) {
               var1x.setEnclosingScope(var1);
            }

            @Override
            public void traverseType(Java.Type var1x) {
               if (var1x.enclosingScope == null) {
                  var1x.setEnclosingScope(var1);
               } else if (var1 != var1x.enclosingScope) {
                  throw new InternalCompilerException("Enclosing scope already set for type \"" + var1x.toString() + "\" at " + var1x.getLocation());
               }

               super.traverseType(var1x);
            }

            @Override
            public void traverseNewInitializedArray(Java.NewInitializedArray var1x) {
               if (var1x.arrayType != null) {
                  var1x.arrayType.setEnclosingScope(var1);
               }

               var1x.arrayInitializer.setEnclosingScope(var1);
            }
         }).visitAtom(this);
      }

      public Java.Scope getEnclosingScope() {
         assert this.enclosingScope != null;
         return this.enclosingScope;
      }

      @Nullable
      public Java.Scope getEnclosingScopeOrNull() {
         return this.enclosingScope;
      }

      @Nullable
      @Override
      public Java.Rvalue toRvalue() {
         return this;
      }

      @Nullable
      public abstract <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX;

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitRvalue(this);
      }

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.ArrayInitializerOrRvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitRvalue(this);
      }
   }

   public static final class RvalueMemberType extends Java.Type {
      public final Java.Rvalue rvalue;
      public final String identifier;

      public RvalueMemberType(Location var1, Java.Rvalue var2, String var3) {
         super(var1);
         this.rvalue = var2;
         this.identifier = var3;
      }

      @Override
      public String toString() {
         return this.identifier;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitType(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeVisitor<R, EX> var1) throws EX {
         return (R)var1.visitRvalueMemberType(this);
      }
   }

   public interface Scope {
      Java.Scope getEnclosingScope();
   }

   public static final class SimpleConstant extends Java.Rvalue {
      @Nullable
      final Object value;

      public SimpleConstant(Location var1) {
         super(var1);
         this.value = null;
      }

      public SimpleConstant(Location var1, byte var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, short var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, int var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, long var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, float var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, double var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, char var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, boolean var2) {
         super(var1);
         this.value = var2;
      }

      public SimpleConstant(Location var1, String var2) {
         super(var1);
         this.value = var2;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSimpleConstant(this);
      }

      @Override
      public String toString() {
         return "[" + this.value + ']';
      }
   }

   public static final class SimpleType extends Java.Type {
      public final IType iType;

      public SimpleType(Location var1, IType var2) {
         super(var1);
         this.iType = var2;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
      }

      @Override
      public Java.Scope getEnclosingScope() {
         throw new AssertionError();
      }

      @Override
      public String toString() {
         return this.iType.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AtomVisitor<R, EX> var1) throws EX {
         return (R)var1.visitType(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.TypeVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSimpleType(this);
      }
   }

   public static final class SingleElementAnnotation extends Java.AbstractAnnotation {
      public final Java.ElementValue elementValue;

      public SingleElementAnnotation(Java.ReferenceType var1, Java.ElementValue var2) {
         super(var1);
         this.elementValue = var2;
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         super.setEnclosingScope(var1);
         this.elementValue.setEnclosingScope(var1);
      }

      @Override
      public String toString() {
         return "@" + this.type + '(' + this.elementValue + ')';
      }

      @Override
      public Java.Type getType() {
         return this.type;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.AnnotationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSingleElementAnnotation(this);
      }
   }

   public abstract static class Statement extends Java.Located implements Java.BlockStatement {
      @Nullable
      private Java.Scope enclosingScope;
      @Nullable
      public Map<String, Java.LocalVariable> localVariables;

      protected Statement(Location var1) {
         super(var1);
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         if (this.enclosingScope == null || var1 == this.enclosingScope) {
            this.enclosingScope = var1;
         } else if (!(var1 instanceof Java.MethodDeclarator) || !"<clinit>".equals(((Java.MethodDeclarator)var1).name)) {
            throw new InternalCompilerException("Enclosing scope is already set for statement \"" + this.toString() + "\" at " + this.getLocation());
         }
      }

      @Override
      public Java.Scope getEnclosingScope() {
         assert this.enclosingScope != null;
         return this.enclosingScope;
      }

      @Nullable
      @Override
      public Java.LocalVariable findLocalVariable(String var1) {
         Map var2 = this.localVariables;
         return var2 == null ? null : (Java.LocalVariable)var2.get(var1);
      }
   }

   public static final class StringLiteral extends Java.Literal {
      public StringLiteral(Location var1, String var2) {
         super(var1, var2);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitStringLiteral(this);
      }
   }

   public static final class SuperConstructorInvocation extends Java.ConstructorInvocation {
      @Nullable
      public final Java.Rvalue qualification;

      public SuperConstructorInvocation(Location var1, @Nullable Java.Rvalue var2, Java.Rvalue[] var3) {
         super(var1, var3);
         this.qualification = var2;
         if (var2 != null) {
            var2.setEnclosingScope(this);
         }
      }

      @Override
      public String toString() {
         return "super()";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ConstructorInvocationVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSuperConstructorInvocation(this);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSuperConstructorInvocation(this);
      }
   }

   public static final class SuperclassFieldAccessExpression extends Java.Lvalue {
      @Nullable
      public final Java.Type qualification;
      public final String fieldName;
      @Nullable
      Java.Rvalue value;

      public SuperclassFieldAccessExpression(Location var1, @Nullable Java.Type var2, String var3) {
         super(var1);
         this.qualification = var2;
         this.fieldName = var3;
      }

      @Override
      public String toString() {
         return (this.qualification != null ? this.qualification.toString() + ".super." : "super.") + this.fieldName;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.LvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSuperclassFieldAccessExpression(this);
      }
   }

   public static final class SuperclassMethodInvocation extends Java.Invocation {
      public SuperclassMethodInvocation(Location var1, String var2, Java.Rvalue[] var3) {
         super(var1, var2, var3);
      }

      @Override
      public String toString() {
         return "super." + this.methodName + "()";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSuperclassMethodInvocation(this);
      }
   }

   public static final class SwitchStatement extends Java.BreakableStatement {
      public final Java.Rvalue condition;
      public final List<Java.SwitchStatement.SwitchBlockStatementGroup> sbsgs;

      public SwitchStatement(Location var1, Java.Rvalue var2, List<Java.SwitchStatement.SwitchBlockStatementGroup> var3) {
         super(var1);
         (this.condition = var2).setEnclosingScope(this);

         for (Java.SwitchStatement.SwitchBlockStatementGroup var5 : this.sbsgs = var3) {
            for (Java.Rvalue var7 : var5.caseLabels) {
               var7.setEnclosingScope(this);
            }

            for (Java.BlockStatement var9 : var5.blockStatements) {
               var9.setEnclosingScope(this);
            }
         }
      }

      @Override
      public String toString() {
         return "switch (" + this.condition + ") { (" + Integer.toString(this.sbsgs.size()) + " statement groups) }";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSwitchStatement(this);
      }

      public static class SwitchBlockStatementGroup extends Java.Located {
         public final List<Java.Rvalue> caseLabels;
         public final boolean hasDefaultLabel;
         public final List<Java.BlockStatement> blockStatements;

         public SwitchBlockStatementGroup(Location var1, List<Java.Rvalue> var2, boolean var3, List<Java.BlockStatement> var4) {
            super(var1);
            this.caseLabels = var2;
            this.hasDefaultLabel = var3;
            this.blockStatements = var4;
         }

         @Override
         public String toString() {
            return this.caseLabels.size() + (this.hasDefaultLabel ? " case label(s) plus DEFAULT" : " case label(s)");
         }
      }
   }

   public static final class SynchronizedStatement extends Java.Statement {
      public final Java.Rvalue expression;
      public final Java.BlockStatement body;
      short monitorLvIndex = -1;

      public SynchronizedStatement(Location var1, Java.Rvalue var2, Java.BlockStatement var3) {
         super(var1);
         (this.expression = var2).setEnclosingScope(this);
         (this.body = var3).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return "synchronized(" + this.expression + ") " + this.body;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitSynchronizedStatement(this);
      }
   }

   public static final class TextBlock extends Java.Literal {
      public TextBlock(Location var1, String var2) {
         super(var1, var2);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitTextBlock(this);
      }
   }

   public static final class ThisReference extends Java.Rvalue {
      @Nullable
      IClass iClass;

      public ThisReference(Location var1) {
         super(var1);
      }

      @Override
      public String toString() {
         return "this";
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitThisReference(this);
      }
   }

   public static final class ThrowStatement extends Java.Statement {
      public final Java.Rvalue expression;

      public ThrowStatement(Location var1, Java.Rvalue var2) {
         super(var1);
         (this.expression = var2).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return "throw " + this.expression + ';';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitThrowStatement(this);
      }
   }

   public static final class TryStatement extends Java.Statement {
      public final List<Java.TryStatement.Resource> resources;
      public final Java.BlockStatement body;
      public final List<Java.CatchClause> catchClauses;
      @Nullable
      public final Java.Block finallY;

      public TryStatement(Location var1, Java.BlockStatement var2, List<Java.CatchClause> var3) {
         this(var1, Collections.emptyList(), var2, var3, null);
      }

      public TryStatement(Location var1, List<Java.TryStatement.Resource> var2, Java.BlockStatement var3, List<Java.CatchClause> var4) {
         this(var1, var2, var3, var4, null);
      }

      public TryStatement(
         Location var1, List<Java.TryStatement.Resource> var2, Java.BlockStatement var3, List<Java.CatchClause> var4, @Nullable Java.Block var5
      ) {
         super(var1);

         for (Java.TryStatement.Resource var7 : this.resources = var2) {
            var7.setEnclosingTryStatement(this);
         }

         (this.body = var3).setEnclosingScope(this);

         for (Java.CatchClause var9 : this.catchClauses = var4) {
            var9.setEnclosingTryStatement(this);
         }

         this.finallY = var5;
         if (var5 != null) {
            var5.setEnclosingScope(this);
         }
      }

      @Override
      public String toString() {
         return "try ... " + Integer.toString(this.catchClauses.size()) + (this.finallY == null ? " catches" : " catches ... finally");
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitTryStatement(this);
      }

      public static class LocalVariableDeclaratorResource extends Java.TryStatement.Resource {
         public final Java.Modifier[] modifiers;
         public final Java.Type type;
         public final Java.VariableDeclarator variableDeclarator;

         public LocalVariableDeclaratorResource(Location var1, Java.Modifier[] var2, Java.Type var3, Java.VariableDeclarator var4) {
            super(var1);
            this.modifiers = var2;
            this.type = var3;
            this.variableDeclarator = var4;
         }

         @Override
         public void setEnclosingTryStatement(Java.TryStatement var1) {
            this.type.setEnclosingScope(var1);
            this.variableDeclarator.setEnclosingScope(var1);
         }

         @Nullable
         @Override
         public <R, EX extends Throwable> R accept(Visitor.TryStatementResourceVisitor<R, EX> var1) throws EX {
            return (R)var1.visitLocalVariableDeclaratorResource(this);
         }

         @Override
         public String toString() {
            return Java.toString(this.modifiers) + this.type + ' ' + this.variableDeclarator;
         }
      }

      public abstract static class Resource extends Java.Located {
         protected Resource(Location var1) {
            super(var1);
         }

         public abstract void setEnclosingTryStatement(Java.TryStatement var1);

         @Nullable
         public abstract <R, EX extends Throwable> R accept(Visitor.TryStatementResourceVisitor<R, EX> var1) throws EX;
      }

      public static class VariableAccessResource extends Java.TryStatement.Resource {
         public final Java.Rvalue variableAccess;

         public VariableAccessResource(Location var1, Java.Rvalue var2) {
            super(var1);
            this.variableAccess = var2;
         }

         @Override
         public void setEnclosingTryStatement(Java.TryStatement var1) {
            this.variableAccess.setEnclosingScope(var1);
         }

         @Nullable
         @Override
         public <R, EX extends Throwable> R accept(Visitor.TryStatementResourceVisitor<R, EX> var1) throws EX {
            return (R)var1.visitVariableAccessResource(this);
         }

         @Override
         public String toString() {
            return this.variableAccess.toString();
         }
      }
   }

   public abstract static class Type extends Java.Atom {
      @Nullable
      private Java.Scope enclosingScope;

      protected Type(Location var1) {
         super(var1);
      }

      public void setEnclosingScope(Java.Scope var1) {
         if (this.enclosingScope == null || var1 == this.enclosingScope) {
            this.enclosingScope = var1;
         } else if (!(var1 instanceof Java.MethodDeclarator) || !"<clinit>".equals(((Java.MethodDeclarator)var1).name)) {
            throw new InternalCompilerException("Enclosing scope already set for type \"" + this.toString() + "\" at " + this.getLocation());
         }
      }

      public Java.Scope getEnclosingScope() {
         assert this.enclosingScope != null : this.getLocation() + ": " + this;
         return this.enclosingScope;
      }

      @Override
      public Java.Type toType() {
         return this;
      }

      @Nullable
      public abstract <R, EX extends Throwable> R accept(Visitor.TypeVisitor<R, EX> var1) throws EX;
   }

   public interface TypeArgument {
      void setEnclosingScope(Java.Scope var1);

      @Nullable
      <R, EX extends Throwable> R accept(Visitor.TypeArgumentVisitor<R, EX> var1) throws EX;
   }

   public interface TypeBodyDeclaration extends Java.Locatable, Java.Scope {
      void setDeclaringType(Java.TypeDeclaration var1);

      Java.TypeDeclaration getDeclaringType();

      Java.Modifier[] getModifiers();

      @Nullable
      <R, EX extends Throwable> R accept(Visitor.TypeBodyDeclarationVisitor<R, EX> var1) throws EX;
   }

   public interface TypeDeclaration extends Java.Annotatable, Java.Locatable, Java.Scope {
      @Nullable
      Java.MemberTypeDeclaration getMemberTypeDeclaration(String var1);

      Collection<Java.MemberTypeDeclaration> getMemberTypeDeclarations();

      @Nullable
      Java.MethodDeclarator getMethodDeclaration(String var1);

      List<Java.MethodDeclarator> getMethodDeclarations();

      String getClassName();

      String createLocalTypeName(String var1);

      String createAnonymousClassName();

      @Nullable
      <R, EX extends Throwable> R accept(Visitor.TypeDeclarationVisitor<R, EX> var1) throws EX;
   }

   public static class TypeParameter {
      public final String name;
      @Nullable
      public final Java.ReferenceType[] bound;

      public TypeParameter(String var1, @Nullable Java.ReferenceType[] var2) {
         assert var1 != null;
         this.name = var1;
         this.bound = var2;
      }

      @Override
      public String toString() {
         return this.bound != null ? this.name + " extends " + Java.join(this.bound, " & ") : this.name;
      }
   }

   public static final class UnaryOperation extends Java.BooleanRvalue {
      public final String operator;
      public final Java.Rvalue operand;

      public UnaryOperation(Location var1, String var2, Java.Rvalue var3) {
         super(var1);
         this.operator = var2;
         this.operand = var3;
      }

      @Override
      public String toString() {
         return this.operator + this.operand.toString();
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.RvalueVisitor<R, EX> var1) throws EX {
         return (R)var1.visitUnaryOperation(this);
      }
   }

   public static final class UsesModuleDirective extends Java.Located implements Java.ModuleDirective {
      public final String[] typeName;

      protected UsesModuleDirective(Location var1, String[] var2) {
         super(var1);
         this.typeName = var2;
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.ModuleDirectiveVisitor<R, EX> var1) throws EX {
         return (R)var1.visitUsesModuleDirective(this);
      }
   }

   public static final class VariableDeclarator extends Java.Located {
      public final String name;
      public final int brackets;
      @Nullable
      public final Java.ArrayInitializerOrRvalue initializer;
      @Nullable
      public Java.LocalVariable localVariable;

      public VariableDeclarator(Location var1, String var2, int var3, @Nullable Java.ArrayInitializerOrRvalue var4) {
         super(var1);
         this.name = var2;
         this.brackets = var3;
         this.initializer = var4;
      }

      public void setEnclosingScope(Java.Scope var1) {
         if (this.initializer != null) {
            this.initializer.setEnclosingScope(var1);
         }
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.name);

         for (int var2 = 0; var2 < this.brackets; var2++) {
            var1.append("[]");
         }

         if (this.initializer != null) {
            var1.append(" = ").append(this.initializer);
         }

         return var1.toString();
      }
   }

   public static final class WhileStatement extends Java.ContinuableStatement {
      public final Java.Rvalue condition;

      public WhileStatement(Location var1, Java.Rvalue var2, Java.BlockStatement var3) {
         super(var1, var3);
         (this.condition = var2).setEnclosingScope(this);
      }

      @Override
      public String toString() {
         return "while (" + this.condition + ") " + this.body + ';';
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(Visitor.BlockStatementVisitor<R, EX> var1) throws EX {
         return (R)var1.visitWhileStatement(this);
      }
   }

   public static class Wildcard implements Java.TypeArgument {
      public static final int BOUNDS_NONE = 0;
      public static final int BOUNDS_EXTENDS = 1;
      public static final int BOUNDS_SUPER = 2;
      public final int bounds;
      @Nullable
      public final Java.ReferenceType referenceType;

      public Wildcard() {
         this(0, null);
      }

      public Wildcard(int var1, @Nullable Java.ReferenceType var2) {
         if (var2 == null) {
            assert var1 == 0;
            this.bounds = var1;
            this.referenceType = null;
         } else {
            assert var1 == 1 || var1 == 2;
            this.bounds = var1;
            this.referenceType = var2;
         }
      }

      @Override
      public void setEnclosingScope(Java.Scope var1) {
         if (this.referenceType != null) {
            this.referenceType.setEnclosingScope(var1);
         }
      }

      @Nullable
      @Override
      public final <R, EX extends Throwable> R accept(Visitor.TypeArgumentVisitor<R, EX> var1) throws EX {
         return (R)var1.visitWildcard(this);
      }

      @Override
      public String toString() {
         return this.bounds == 1 ? "? extends " + this.referenceType : (this.bounds == 2 ? "? super " + this.referenceType : "?");
      }
   }
}
