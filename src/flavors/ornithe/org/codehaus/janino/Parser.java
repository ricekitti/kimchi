package org.codehaus.janino;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.compiler.Location;
import org.codehaus.commons.compiler.WarningHandler;
import org.codehaus.commons.nullanalysis.Nullable;

public class Parser {
   private final Scanner scanner;
   private final TokenStream tokenStream;
   @Nullable
   private String docComment;
   private static final String[] ACCESS_MODIFIER_KEYWORDS = new String[]{
      "public", "protected", "private", "static", "abstract", "final", "native", "synchronized", "transient", "volatile", "strictfp", "default", "transitive"
   };
   private boolean preferParametrizedTypes;
   private int sourceVersion = -1;
   @Nullable
   private WarningHandler warningHandler;
   private static final List<Set<String>> MUTUALLY_EXCLUSIVE_ACCESS_MODIFIERS = Arrays.asList(
      new HashSet<>(Arrays.asList("public", "protected", "private")), new HashSet<>(Arrays.asList("abstract", "final"))
   );

   public Parser(Scanner var1) {
      this(var1, new TokenStreamImpl(var1));
   }

   public Parser(Scanner var1, TokenStream var2) {
      (this.scanner = var1).setIgnoreWhiteSpace(true);
      this.tokenStream = var2;
   }

   @Nullable
   public String doc() {
      String var1 = this.docComment;
      this.docComment = null;
      return var1;
   }

   public Scanner getScanner() {
      return this.scanner;
   }

   public Java.AbstractCompilationUnit parseAbstractCompilationUnit() throws CompileException, IOException {
      String var1 = this.doc();
      Java.Modifier[] var2 = this.parseModifiers();
      Java.PackageDeclaration var3 = null;
      if (this.peek("package")) {
         var3 = this.parsePackageDeclarationRest(var1, var2);
         var1 = this.doc();
         var2 = this.parseModifiers();
      }

      ArrayList var5 = new ArrayList();

      while (this.peek("import")) {
         if (var2.length > 0) {
            this.warning("import.modifiers", "No modifiers allowed on import declarations");
         }

         if (var1 != null) {
            this.warning("import.doc_comment", "Doc comment on import declaration");
         }

         var5.add(this.parseImportDeclaration());
         var1 = this.doc();
         var2 = this.parseModifiers();
      }

      Java.AbstractCompilationUnit.ImportDeclaration[] var4 = var5.toArray(new Java.AbstractCompilationUnit.ImportDeclaration[var5.size()]);
      if (this.peek("open", "module") != -1) {
         return new Java.ModularCompilationUnit(this.location().getFileName(), var4, this.parseModuleDeclarationRest(var2));
      }

      Java.CompilationUnit var6 = new Java.CompilationUnit(this.location().getFileName(), var4);
      var6.setPackageDeclaration(var3);
      if (this.peek(TokenType.END_OF_INPUT)) {
         return var6;
      }

      var6.addPackageMemberTypeDeclaration(this.parsePackageMemberTypeDeclarationRest(var1, var2));

      while (!this.peek(TokenType.END_OF_INPUT)) {
         if (!this.peekRead(";")) {
            var6.addPackageMemberTypeDeclaration(this.parsePackageMemberTypeDeclaration());
         }
      }

      return var6;
   }

   public Java.ModuleDeclaration parseModuleDeclarationRest(Java.Modifier[] var1) throws CompileException, IOException {
      boolean var2 = this.peekRead("open");
      this.read("module");
      String[] var3 = this.parseQualifiedIdentifier();
      this.read("(");
      ArrayList var4 = new ArrayList();

      while (!this.peekRead(")")) {
         Java.Located var5;
         switch (this.read("requires", "exports", "opens", "uses", "provides")) {
            case 0:
               var5 = new Java.RequiresModuleDirective(this.location(), this.parseModifiers(), this.parseQualifiedIdentifier());
               break;
            case 1:
               String[] var10 = this.parseQualifiedIdentifier();
               String[][] var12;
               if (!this.peekRead("to")) {
                  var12 = null;
               } else {
                  ArrayList var13 = new ArrayList();
                  var13.add(this.parseQualifiedIdentifier());

                  while (this.peekRead(",")) {
                     var13.add(this.parseQualifiedIdentifier());
                  }

                  var12 = var13.toArray(new String[var13.size()][]);
               }

               var5 = new Java.ExportsModuleDirective(this.location(), var10, var12);
               break;
            case 2:
               String[] var9 = this.parseQualifiedIdentifier();
               String[][] var11;
               if (!this.peekRead("to")) {
                  var11 = null;
               } else {
                  ArrayList var8 = new ArrayList();
                  var8.add(this.parseQualifiedIdentifier());

                  while (this.peekRead(",")) {
                     var8.add(this.parseQualifiedIdentifier());
                  }

                  var11 = var8.toArray(new String[var8.size()][]);
               }

               var5 = new Java.OpensModuleDirective(this.location(), var9, var11);
               break;
            case 3:
               var5 = new Java.UsesModuleDirective(this.location(), this.parseQualifiedIdentifier());
               break;
            case 4:
               String[] var6 = this.parseQualifiedIdentifier();
               this.read("with");
               ArrayList var7 = new ArrayList();
               var7.add(this.parseQualifiedIdentifier());

               while (this.peekRead(",")) {
                  var7.add(this.parseQualifiedIdentifier());
               }

               var5 = new Java.ProvidesModuleDirective(this.location(), var6, var7.toArray(new String[var7.size()][]));
               break;
            default:
               throw new AssertionError();
         }

         this.read(";");
         var4.add(var5);
      }

      return new Java.ModuleDeclaration(this.location(), var1, var2, var3, var4.toArray(new Java.ModuleDirective[var4.size()]));
   }

   public Java.PackageDeclaration parsePackageDeclaration() throws CompileException, IOException {
      return this.parsePackageDeclarationRest(this.doc(), this.parseModifiers());
   }

   public Java.PackageDeclaration parsePackageDeclarationRest(@Nullable String var1, Java.Modifier[] var2) throws CompileException, IOException {
      this.packageModifiers(var2);
      this.read("package");
      Location var3 = this.location();
      String var4 = join(this.parseQualifiedIdentifier(), ".");
      this.read(";");
      this.verifyStringIsConventionalPackageName(var4, var3);
      return new Java.PackageDeclaration(var3, var4);
   }

   public Java.AbstractCompilationUnit.ImportDeclaration parseImportDeclaration() throws CompileException, IOException {
      this.read("import");
      Java.AbstractCompilationUnit.ImportDeclaration var1 = this.parseImportDeclarationBody();
      this.read(";");
      return var1;
   }

   public Java.AbstractCompilationUnit.ImportDeclaration parseImportDeclarationBody() throws CompileException, IOException {
      Location var1 = this.location();
      boolean var2 = this.peekRead("static");
      ArrayList var3 = new ArrayList();
      var3.add(this.read(TokenType.IDENTIFIER));

      while (this.peek(".")) {
         this.read(".");
         if (this.peekRead("*")) {
            String[] var4 = var3.toArray(new String[var3.size()]);
            return var2
               ? new Java.AbstractCompilationUnit.StaticImportOnDemandDeclaration(var1, var4)
               : new Java.AbstractCompilationUnit.TypeImportOnDemandDeclaration(var1, var4);
         }

         var3.add(this.read(TokenType.IDENTIFIER));
      }

      String[] var5 = var3.toArray(new String[var3.size()]);
      return var2
         ? new Java.AbstractCompilationUnit.SingleStaticImportDeclaration(var1, var5)
         : new Java.AbstractCompilationUnit.SingleTypeImportDeclaration(var1, var5);
   }

   public String[] parseQualifiedIdentifier() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();
      var1.add(this.read(TokenType.IDENTIFIER));

      while (this.peek(".") && this.peekNextButOne().type == TokenType.IDENTIFIER) {
         this.read();
         var1.add(this.read(TokenType.IDENTIFIER));
      }

      return var1.toArray(new String[var1.size()]);
   }

   public Java.PackageMemberTypeDeclaration parsePackageMemberTypeDeclaration() throws CompileException, IOException {
      return this.parsePackageMemberTypeDeclarationRest(this.doc(), this.parseModifiers());
   }

   private Java.PackageMemberTypeDeclaration parsePackageMemberTypeDeclarationRest(@Nullable String var1, Java.Modifier[] var2) throws CompileException, IOException {
      switch (this.read("class", "enum", "interface", "@")) {
         case 0:
            if (var1 == null) {
               this.warning("CDCM", "Class doc comment missing");
            }

            return (Java.PackageMemberClassDeclaration)this.parseClassDeclarationRest(var1, var2, Parser.ClassDeclarationContext.COMPILATION_UNIT);
         case 1:
            if (var1 == null) {
               this.warning("EDCM", "Enum doc comment missing");
            }

            return (Java.PackageMemberEnumDeclaration)this.parseEnumDeclarationRest(var1, var2, Parser.ClassDeclarationContext.COMPILATION_UNIT);
         case 2:
            if (var1 == null) {
               this.warning("IDCM", "Interface doc comment missing");
            }

            return (Java.PackageMemberInterfaceDeclaration)this.parseInterfaceDeclarationRest(var1, var2, Parser.InterfaceDeclarationContext.COMPILATION_UNIT);
         case 3:
            this.read("interface");
            if (var1 == null) {
               this.warning("ATDCM", "Annotation type doc comment missing");
            }

            return (Java.PackageMemberAnnotationTypeDeclaration)this.parseAnnotationTypeDeclarationRest(
               var1, var2, Parser.InterfaceDeclarationContext.COMPILATION_UNIT
            );
         default:
            throw new IllegalStateException();
      }
   }

   public Java.Modifier[] parseModifiers() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();

      while (true) {
         Java.Modifier var2 = this.parseOptionalModifier();
         if (var2 == null) {
            return var1.toArray(new Java.Modifier[var1.size()]);
         }

         var1.add(var2);
      }
   }

   @Nullable
   public Java.Modifier parseOptionalModifier() throws CompileException, IOException {
      if (this.peek("@")) {
         return this.peekNextButOne().value.equals("interface") ? null : this.parseAnnotation();
      }

      int var1 = this.peekRead(ACCESS_MODIFIER_KEYWORDS);
      return var1 == -1 ? null : new Java.AccessModifier(ACCESS_MODIFIER_KEYWORDS[var1], this.location());
   }

   private Java.Annotation parseAnnotation() throws CompileException, IOException {
      this.read("@");
      Java.ReferenceType var1 = new Java.ReferenceType(this.location(), new Java.Annotation[0], this.parseQualifiedIdentifier(), null);
      if (!this.peekRead("(")) {
         return new Java.MarkerAnnotation(var1);
      }

      if (this.peek(TokenType.IDENTIFIER) && this.peekNextButOne("=")) {
         Java.ElementValuePair[] var4;
         if (this.peekRead(")")) {
            var4 = new Java.ElementValuePair[0];
         } else {
            ArrayList var3 = new ArrayList();

            do {
               var3.add(this.parseElementValuePair());
            } while (this.read(",", ")") == 0);

            var4 = var3.toArray(new Java.ElementValuePair[var3.size()]);
         }

         return new Java.NormalAnnotation(var1, var4);
      } else {
         Java.ElementValue var2 = this.parseElementValue();
         this.read(")");
         return new Java.SingleElementAnnotation(var1, var2);
      }
   }

   private Java.ElementValuePair parseElementValuePair() throws CompileException, IOException {
      String var1 = this.read(TokenType.IDENTIFIER);
      this.read("=");
      return new Java.ElementValuePair(var1, this.parseElementValue());
   }

   private Java.ElementValue parseElementValue() throws CompileException, IOException {
      if (this.peek("@")) {
         return this.parseAnnotation();
      } else {
         return this.peek("{") ? this.parseElementValueArrayInitializer() : this.parseConditionalAndExpression().toRvalueOrCompileException();
      }
   }

   private Java.ElementValue parseElementValueArrayInitializer() throws CompileException, IOException {
      this.read("{");
      Location var1 = this.location();
      ArrayList var2 = new ArrayList();

      while (!this.peekRead("}")) {
         if (!this.peekRead(",")) {
            var2.add(this.parseElementValue());
         }
      }

      return new Java.ElementValueArrayInitializer(var2.toArray(new Java.ElementValue[var2.size()]), var1);
   }

   public Java.NamedClassDeclaration parseClassDeclarationRest(@Nullable String var1, Java.Modifier[] var2, Parser.ClassDeclarationContext var3) throws CompileException, IOException {
      Location var4 = this.location();
      String var5 = this.read(TokenType.IDENTIFIER);
      this.verifyIdentifierIsConventionalClassOrInterfaceName(var5, var4);
      Java.TypeParameter[] var6 = this.parseTypeParametersOpt();
      Java.ReferenceType var7 = null;
      if (this.peekRead("extends")) {
         var7 = this.parseReferenceType();
      }

      Java.ReferenceType[] var8 = new Java.ReferenceType[0];
      if (this.peekRead("implements")) {
         var8 = this.parseReferenceTypeList();
      }

      Java.NamedClassDeclaration var9;
      if (var3 == Parser.ClassDeclarationContext.COMPILATION_UNIT) {
         var9 = new Java.PackageMemberClassDeclaration(var4, var1, this.packageMemberClassModifiers(var2), var5, var6, var7, var8);
      } else if (var3 == Parser.ClassDeclarationContext.TYPE_DECLARATION) {
         var9 = new Java.MemberClassDeclaration(var4, var1, this.classModifiers(var2), var5, var6, var7, var8);
      } else {
         if (var3 != Parser.ClassDeclarationContext.BLOCK) {
            throw new InternalCompilerException("SNO: Class declaration in unexpected context " + var3);
         }

         var9 = new Java.LocalClassDeclaration(var4, var1, this.classModifiers(var2), var5, var6, var7, var8);
      }

      this.parseClassBody(var9);
      return var9;
   }

   public Java.EnumDeclaration parseEnumDeclarationRest(@Nullable String var1, Java.Modifier[] var2, Parser.ClassDeclarationContext var3) throws CompileException, IOException {
      Location var4 = this.location();
      String var5 = this.read(TokenType.IDENTIFIER);
      this.verifyIdentifierIsConventionalClassOrInterfaceName(var5, var4);
      if (this.peekRead("<")) {
         throw this.compileException("Enum declaration must not have type parameters");
      }

      if (this.peekRead("extends")) {
         throw this.compileException("Enum declaration must not have an EXTENDS clause");
      }

      Java.ReferenceType[] var6 = new Java.ReferenceType[0];
      if (this.peekRead("implements")) {
         var6 = this.parseReferenceTypeList();
      }

      Java.NamedClassDeclaration var7;
      if (var3 == Parser.ClassDeclarationContext.COMPILATION_UNIT) {
         var7 = new Java.PackageMemberEnumDeclaration(var4, var1, this.classModifiers(var2), var5, var6);
      } else {
         if (var3 != Parser.ClassDeclarationContext.TYPE_DECLARATION) {
            throw new InternalCompilerException("SNO: Enum declaration in unexpected context " + var3);
         }

         var7 = new Java.MemberEnumDeclaration(var4, var1, this.classModifiers(var2), var5, var6);
      }

      this.parseEnumBody(var7);
      return var7;
   }

   public void parseClassBody(Java.AbstractClassDeclaration var1) throws CompileException, IOException {
      this.read("{");

      while (!this.peekRead("}")) {
         this.parseClassBodyDeclaration(var1);
      }
   }

   public void parseEnumBody(Java.EnumDeclaration var1) throws CompileException, IOException {
      this.read("{");

      while (this.peek(";", "}") == -1) {
         var1.addConstant(this.parseEnumConstant());
         if (!this.peekRead(",")) {
            break;
         }
      }

      while (!this.peekRead("}")) {
         this.parseClassBodyDeclaration((Java.AbstractClassDeclaration)var1);
      }
   }

   public Java.EnumConstant parseEnumConstant() throws CompileException, IOException {
      Java.EnumConstant var1 = new Java.EnumConstant(
         this.location(),
         this.doc(),
         this.enumConstantModifiers(this.parseModifiers()),
         this.read(TokenType.IDENTIFIER),
         this.peek("(") ? this.parseArguments() : null
      );
      if (this.peek("{")) {
         this.parseClassBody(var1);
      }

      return var1;
   }

   public void parseClassBodyDeclaration(Java.AbstractClassDeclaration var1) throws CompileException, IOException {
      if (!this.peekRead(";")) {
         String var2 = this.doc();
         Java.Modifier[] var3 = this.parseModifiers();
         if (this.peek("{")) {
            if (hasAccessModifierOtherThan(var3, "static")) {
               throw this.compileException("Only access flag \"static\" allowed on initializer");
            }

            Java.Initializer var10 = new Java.Initializer(this.location(), var3, this.parseBlock());
            var1.addInitializer(var10);
         } else if (this.peekRead("void")) {
            Location var9 = this.location();
            String var12 = this.read(TokenType.IDENTIFIER);
            var1.addDeclaredMethod(
               this.parseMethodDeclarationRest(
                  var2,
                  this.methodModifiers(var3),
                  null,
                  new Java.PrimitiveType(var9, Java.Primitive.VOID),
                  var12,
                  false,
                  Parser.MethodDeclarationContext.CLASS_DECLARATION
               )
            );
         } else if (this.peekRead("class")) {
            if (var2 == null) {
               this.warning("MCDCM", "Member class doc comment missing");
            }

            var1.addMemberTypeDeclaration(
               (Java.MemberTypeDeclaration)this.parseClassDeclarationRest(var2, this.classModifiers(var3), Parser.ClassDeclarationContext.TYPE_DECLARATION)
            );
         } else if (this.peekRead("enum")) {
            if (var2 == null) {
               this.warning("MEDCM", "Member enum doc comment missing");
            }

            var1.addMemberTypeDeclaration(
               (Java.MemberTypeDeclaration)this.parseEnumDeclarationRest(var2, this.classModifiers(var3), Parser.ClassDeclarationContext.TYPE_DECLARATION)
            );
         } else if (this.peekRead("interface")) {
            if (var2 == null) {
               this.warning("MIDCM", "Member interface doc comment missing");
            }

            var1.addMemberTypeDeclaration(
               (Java.MemberTypeDeclaration)this.parseInterfaceDeclarationRest(
                  var2, this.interfaceModifiers(var3), Parser.InterfaceDeclarationContext.NAMED_TYPE_DECLARATION
               )
            );
         } else if (this.peek("@") && this.peekNextButOne("interface")) {
            this.read();
            this.read();
            if (var2 == null) {
               this.warning("MATDCM", "Member annotation type doc comment missing", this.location());
            }

            var1.addMemberTypeDeclaration(
               (Java.MemberTypeDeclaration)this.parseInterfaceDeclarationRest(
                  var2, this.interfaceModifiers(var3), Parser.InterfaceDeclarationContext.NAMED_TYPE_DECLARATION
               )
            );
         } else if (var1 instanceof Java.NamedClassDeclaration
            && this.peek().value.equals(((Java.NamedClassDeclaration)var1).getName())
            && this.peekNextButOne("(")) {
            if (var2 == null) {
               this.warning("CDCM", "Constructor doc comment missing", this.location());
            }

            var1.addConstructor(this.parseConstructorDeclarator(var2, this.constructorModifiers(var3)));
         } else {
            Java.TypeParameter[] var4 = this.parseTypeParametersOpt();
            if (this.peekRead("void")) {
               String var11 = this.read(TokenType.IDENTIFIER);
               var1.addDeclaredMethod(
                  this.parseMethodDeclarationRest(
                     var2,
                     this.methodModifiers(var3),
                     var4,
                     new Java.PrimitiveType(this.location(), Java.Primitive.VOID),
                     var11,
                     false,
                     Parser.MethodDeclarationContext.CLASS_DECLARATION
                  )
               );
            } else {
               Java.Type var5 = this.parseType();
               Location var6 = this.location();
               String var7 = this.read(TokenType.IDENTIFIER);
               if (this.peek("(")) {
                  var1.addDeclaredMethod(
                     this.parseMethodDeclarationRest(
                        var2, this.methodModifiers(var3), var4, var5, var7, false, Parser.MethodDeclarationContext.CLASS_DECLARATION
                     )
                  );
               } else {
                  if (var4 != null) {
                     throw this.compileException("Type parameters not allowed on field declaration");
                  }

                  if (var2 == null) {
                     this.warning("FDCM", "Field doc comment missing", this.location());
                  }

                  Java.FieldDeclaration var8 = new Java.FieldDeclaration(var6, var2, this.fieldModifiers(var3), var5, this.parseFieldDeclarationRest(var7));
                  this.read(";");
                  var1.addFieldDeclaration(var8);
               }
            }
         }
      }
   }

   public Java.InterfaceDeclaration parseInterfaceDeclarationRest(@Nullable String var1, Java.Modifier[] var2, Parser.InterfaceDeclarationContext var3) throws CompileException, IOException {
      Location var4 = this.location();
      String var5 = this.read(TokenType.IDENTIFIER);
      this.verifyIdentifierIsConventionalClassOrInterfaceName(var5, var4);
      Java.TypeParameter[] var6 = this.parseTypeParametersOpt();
      Java.ReferenceType[] var7 = new Java.ReferenceType[0];
      if (this.peekRead("extends")) {
         var7 = this.parseReferenceTypeList();
      }

      Java.InterfaceDeclaration var8;
      if (var3 == Parser.InterfaceDeclarationContext.COMPILATION_UNIT) {
         var8 = new Java.PackageMemberInterfaceDeclaration(var4, var1, this.packageMemberInterfaceModifiers(var2), var5, var6, var7);
      } else {
         if (var3 != Parser.InterfaceDeclarationContext.NAMED_TYPE_DECLARATION) {
            throw new InternalCompilerException("SNO: Interface declaration in unexpected context " + var3);
         }

         var8 = new Java.MemberInterfaceDeclaration(var4, var1, this.interfaceModifiers(var2), var5, var6, var7);
      }

      this.parseInterfaceBody(var8);
      return var8;
   }

   public Java.AnnotationTypeDeclaration parseAnnotationTypeDeclarationRest(
      @Nullable String var1, Java.Modifier[] var2, Parser.InterfaceDeclarationContext var3
   ) throws CompileException, IOException {
      Location var4 = this.location();
      String var5 = this.read(TokenType.IDENTIFIER);
      this.verifyIdentifierIsConventionalClassOrInterfaceName(var5, var4);
      Java.InterfaceDeclaration var6;
      if (var3 == Parser.InterfaceDeclarationContext.COMPILATION_UNIT) {
         var6 = new Java.PackageMemberAnnotationTypeDeclaration(var4, var1, this.packageMemberInterfaceModifiers(var2), var5);
      } else {
         if (var3 != Parser.InterfaceDeclarationContext.NAMED_TYPE_DECLARATION) {
            throw new InternalCompilerException("SNO: Annotation type declaration in unexpected context " + var3);
         }

         var6 = new Java.MemberAnnotationTypeDeclaration(var4, var1, this.interfaceModifiers(var2), var5);
      }

      this.parseInterfaceBody(var6);
      return var6;
   }

   public void parseInterfaceBody(Java.InterfaceDeclaration var1) throws CompileException, IOException {
      this.read("{");

      while (!this.peekRead("}")) {
         if (!this.peekRead(";")) {
            String var2 = this.doc();
            Java.Modifier[] var3 = this.parseModifiers();
            if (this.peekRead("void")) {
               var1.addDeclaredMethod(
                  this.parseMethodDeclarationRest(
                     var2,
                     var3,
                     null,
                     new Java.PrimitiveType(this.location(), Java.Primitive.VOID),
                     this.read(TokenType.IDENTIFIER),
                     true,
                     var1 instanceof Java.AnnotationTypeDeclaration
                        ? Parser.MethodDeclarationContext.ANNOTATION_TYPE_DECLARATION
                        : Parser.MethodDeclarationContext.INTERFACE_DECLARATION
                  )
               );
            } else if (this.peekRead("class")) {
               if (var2 == null) {
                  this.warning("MCDCM", "Member class doc comment missing", this.location());
               }

               if (hasAccessModifier(var3, "default")) {
                  throw this.compileException("Modifier \"default\" not allowed on member class declaration");
               }

               var1.addMemberTypeDeclaration(
                  (Java.MemberTypeDeclaration)this.parseClassDeclarationRest(var2, this.classModifiers(var3), Parser.ClassDeclarationContext.TYPE_DECLARATION)
               );
            } else if (this.peekRead("enum")) {
               if (var2 == null) {
                  this.warning("MEDCM", "Member enum doc comment missing", this.location());
               }

               if (hasAccessModifier(var3, "default")) {
                  throw this.compileException("Modifier \"default\" not allowed on member enum declaration");
               }

               var1.addMemberTypeDeclaration(
                  (Java.MemberTypeDeclaration)this.parseClassDeclarationRest(var2, this.classModifiers(var3), Parser.ClassDeclarationContext.TYPE_DECLARATION)
               );
            } else if (this.peekRead("interface")) {
               if (var2 == null) {
                  this.warning("MIDCM", "Member interface doc comment missing", this.location());
               }

               if (hasAccessModifier(var3, "default")) {
                  throw this.compileException("Modifier \"default\" not allowed on member interface declaration");
               }

               var1.addMemberTypeDeclaration(
                  (Java.MemberTypeDeclaration)this.parseInterfaceDeclarationRest(
                     var2, this.interfaceModifiers(var3), Parser.InterfaceDeclarationContext.NAMED_TYPE_DECLARATION
                  )
               );
            } else if (this.peek("@") && this.peekNextButOne("interface")) {
               this.read();
               this.read();
               if (var2 == null) {
                  this.warning("MATDCM", "Member annotation type doc comment missing", this.location());
               }

               if (hasAccessModifier(var3, "default")) {
                  throw this.compileException("Modifier \"default\" not allowed on member annotation type declaration");
               }

               var1.addMemberTypeDeclaration(
                  (Java.MemberTypeDeclaration)this.parseInterfaceDeclarationRest(
                     var2, this.interfaceModifiers(var3), Parser.InterfaceDeclarationContext.NAMED_TYPE_DECLARATION
                  )
               );
            } else {
               Java.TypeParameter[] var4 = this.parseTypeParametersOpt();
               if (this.peekRead("void")) {
                  Location var5 = this.location();
                  String var6 = this.read(TokenType.IDENTIFIER);
                  var1.addDeclaredMethod(
                     this.parseMethodDeclarationRest(
                        var2,
                        var3,
                        var4,
                        new Java.PrimitiveType(var5, Java.Primitive.VOID),
                        var6,
                        true,
                        var1 instanceof Java.AnnotationTypeDeclaration
                           ? Parser.MethodDeclarationContext.ANNOTATION_TYPE_DECLARATION
                           : Parser.MethodDeclarationContext.INTERFACE_DECLARATION
                     )
                  );
               } else {
                  Java.Type var9 = this.parseType();
                  String var10 = this.read(TokenType.IDENTIFIER);
                  Location var7 = this.location();
                  if (this.peek("(")) {
                     if (this.getSourceVersion() < 8 && hasAccessModifier(var3, "static")) {
                        throw this.compileException("Static interface methods only available for source version 8+");
                     }

                     var1.addDeclaredMethod(
                        this.parseMethodDeclarationRest(
                           var2,
                           var3,
                           var4,
                           var9,
                           var10,
                           true,
                           var1 instanceof Java.AnnotationTypeDeclaration
                              ? Parser.MethodDeclarationContext.ANNOTATION_TYPE_DECLARATION
                              : Parser.MethodDeclarationContext.INTERFACE_DECLARATION
                        )
                     );
                  } else {
                     if (var4 != null) {
                        throw this.compileException("Type parameters not allowed with constant declaration");
                     }

                     if (var2 == null) {
                        this.warning("CDCM", "Constant doc comment missing", this.location());
                     }

                     if (hasAccessModifier(var3, "default")) {
                        throw this.compileException("Modifier \"default\" not allowed for constants");
                     }

                     Java.FieldDeclaration var8 = new Java.FieldDeclaration(
                        var7, var2, this.constantModifiers(var3), var9, this.parseFieldDeclarationRest(var10)
                     );
                     var1.addConstantDeclaration(var8);
                  }
               }
            }
         }
      }
   }

   public Java.ConstructorDeclarator parseConstructorDeclarator(@Nullable String var1, Java.Modifier[] var2) throws CompileException, IOException {
      this.read(TokenType.IDENTIFIER);
      Java.FunctionDeclarator.FormalParameters var3 = this.parseFormalParameters();
      Java.ReferenceType[] var4;
      if (this.peekRead("throws")) {
         var4 = this.parseReferenceTypeList();
      } else {
         var4 = new Java.ReferenceType[0];
      }

      Location var5 = this.location();
      this.read("{");
      Java.ConstructorInvocation var6 = null;
      ArrayList var7 = new ArrayList();
      if (this.peek("this", "super", "new", "void", "byte", "char", "short", "int", "long", "float", "double", "boolean") != -1
         || this.peekLiteral()
         || this.peek(TokenType.IDENTIFIER)) {
         Java.Atom var8 = this.parseExpressionOrType();
         if (var8 instanceof Java.ConstructorInvocation) {
            this.read(";");
            var6 = (Java.ConstructorInvocation)var8;
         } else {
            Java.Statement var9;
            if (this.peek(TokenType.IDENTIFIER)) {
               Java.Type var10 = var8.toTypeOrCompileException();
               var9 = new Java.LocalVariableDeclarationStatement(var8.getLocation(), new Java.Modifier[0], var10, this.parseVariableDeclarators());
               this.read(";");
            } else {
               var9 = new Java.ExpressionStatement(var8.toRvalueOrCompileException());
               this.read(";");
            }

            var7.add(var9);
         }
      }

      var7.addAll(this.parseBlockStatements());
      this.read("}");
      return new Java.ConstructorDeclarator(var5, var1, this.constructorModifiers(var2), var3, var4, var6, var7);
   }

   public Java.MethodDeclarator parseMethodDeclaration() throws CompileException, IOException {
      return this.parseMethodDeclaration(false, Parser.MethodDeclarationContext.CLASS_DECLARATION);
   }

   public Java.MethodDeclarator parseMethodDeclaration(boolean var1, Parser.MethodDeclarationContext var2) throws CompileException, IOException {
      return this.parseMethodDeclarationRest(
         this.doc(), this.parseModifiers(), this.parseTypeParametersOpt(), this.parseVoidOrType(), this.read(TokenType.IDENTIFIER), var1, var2
      );
   }

   public Java.Type parseVoidOrType() throws CompileException, IOException {
      return this.peekRead("void") ? new Java.PrimitiveType(this.location(), Java.Primitive.VOID) : this.parseType();
   }

   public Java.MethodDeclarator parseMethodDeclarationRest(
      @Nullable String var1,
      Java.Modifier[] var2,
      @Nullable Java.TypeParameter[] var3,
      Java.Type var4,
      String var5,
      boolean var6,
      Parser.MethodDeclarationContext var7
   ) throws CompileException, IOException {
      Location var8 = this.location();
      if (var1 == null) {
         this.warning("MDCM", "Method doc comment missing", var8);
      }

      if (this.getSourceVersion() < 8 && hasAccessModifier(var2, "default")) {
         throw this.compileException("Default interface methods only available for source version 8+");
      }

      this.verifyIdentifierIsConventionalMethodName(var5, var8);
      Java.FunctionDeclarator.FormalParameters var9 = this.parseFormalParameters();

      for (int var10 = this.parseBracketsOpt(); var10 > 0; var10--) {
         var4 = new Java.ArrayType(var4);
      }

      Java.ReferenceType[] var13;
      if (this.peekRead("throws")) {
         var13 = this.parseReferenceTypeList();
      } else {
         var13 = new Java.ReferenceType[0];
      }

      Java.ElementValue var11 = var6 && this.peekRead("default") ? this.parseElementValue() : null;
      List var12;
      if (this.peekRead(";")) {
         var12 = null;
      } else {
         if (hasAccessModifier(var2, "abstract", "native")) {
            throw this.compileException("Abstract or native method must not have a body");
         }

         this.read("{");
         var12 = this.parseBlockStatements();
         this.read("}");
      }

      return new Java.MethodDeclarator(
         var8,
         var1,
         var7 == Parser.MethodDeclarationContext.ANNOTATION_TYPE_DECLARATION
            ? this.annotationTypeElementModifiers(var2)
            : (
               var7 == Parser.MethodDeclarationContext.CLASS_DECLARATION
                  ? this.methodModifiers(var2)
                  : (var7 == Parser.MethodDeclarationContext.INTERFACE_DECLARATION ? this.interfaceMethodModifiers(var2) : new Java.Modifier[1])
            ),
         var3,
         var4,
         var5,
         var9,
         var13,
         var11,
         var12
      );
   }

   private int getSourceVersion() {
      if (this.sourceVersion == -1) {
         this.sourceVersion = 11;
      }

      return this.sourceVersion;
   }

   public Java.ArrayInitializerOrRvalue parseVariableInitializer() throws CompileException, IOException {
      return this.peek("{") ? this.parseArrayInitializer() : this.parseExpression();
   }

   public Java.ArrayInitializer parseArrayInitializer() throws CompileException, IOException {
      this.read("{");
      Location var1 = this.location();
      ArrayList var2 = new ArrayList();

      while (!this.peekRead("}")) {
         var2.add(this.parseVariableInitializer());
         if (this.peekRead("}")) {
            break;
         }

         this.read(",");
      }

      return new Java.ArrayInitializer(var1, var2.toArray(new Java.ArrayInitializerOrRvalue[var2.size()]));
   }

   public Java.FunctionDeclarator.FormalParameters parseFormalParameters() throws CompileException, IOException {
      this.read("(");
      if (this.peekRead(")")) {
         return new Java.FunctionDeclarator.FormalParameters(this.location());
      }

      Java.FunctionDeclarator.FormalParameters var1 = this.parseFormalParameterList();
      this.read(")");
      return var1;
   }

   public Java.FunctionDeclarator.FormalParameters parseFormalParameterList() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();
      boolean[] var2 = new boolean[1];

      while (!var2[0]) {
         var1.add(this.parseFormalParameter(var2));
         if (!this.peekRead(",")) {
            return new Java.FunctionDeclarator.FormalParameters(
               this.location(), var1.toArray(new Java.FunctionDeclarator.FormalParameter[var1.size()]), var2[0]
            );
         }
      }

      throw this.compileException("Only the last parameter may have an ellipsis");
   }

   public Java.FunctionDeclarator.FormalParameters parseFormalParameterListRest(Java.Type var1) throws CompileException, IOException {
      ArrayList var2 = new ArrayList();
      boolean[] var3 = new boolean[1];
      var2.add(this.parseFormalParameterRest(new Java.Modifier[0], var1, var3));

      while (this.peekRead(",")) {
         if (var3[0]) {
            throw this.compileException("Only the last parameter may have an ellipsis");
         }

         var2.add(this.parseFormalParameter(var3));
      }

      return new Java.FunctionDeclarator.FormalParameters(this.location(), var2.toArray(new Java.FunctionDeclarator.FormalParameter[var2.size()]), var3[0]);
   }

   public Java.FunctionDeclarator.FormalParameter parseFormalParameter(boolean[] var1) throws CompileException, IOException {
      Java.Modifier[] var2 = this.parseModifiers();
      if (hasAccessModifier(var2, "default")) {
         throw this.compileException("Modifier \"default\" not allowed on formal parameters");
      } else {
         return this.parseFormalParameterRest(var2, this.parseType(), var1);
      }
   }

   public Java.FunctionDeclarator.FormalParameter parseFormalParameterRest(Java.Modifier[] var1, Java.Type var2, boolean[] var3) throws CompileException, IOException {
      if (this.peekRead(".")) {
         this.read(".");
         this.read(".");
         var3[0] = true;
      }

      Location var4 = this.location();
      String var5 = this.read(TokenType.IDENTIFIER);
      this.verifyIdentifierIsConventionalLocalVariableOrParameterName(var5, var4);

      for (int var6 = this.parseBracketsOpt(); var6 > 0; var6--) {
         var2 = new Java.ArrayType(var2);
      }

      return new Java.FunctionDeclarator.FormalParameter(var4, var1, var2, var5);
   }

   public Java.CatchParameter parseCatchParameter() throws CompileException, IOException {
      Java.Modifier[] var1 = this.parseModifiers();
      this.variableModifiers(var1);
      ArrayList var2 = new ArrayList();
      var2.add(this.parseReferenceType());

      while (this.peekRead("|")) {
         var2.add(this.parseReferenceType());
      }

      Location var3 = this.location();
      String var4 = this.read(TokenType.IDENTIFIER);
      this.verifyIdentifierIsConventionalLocalVariableOrParameterName(var4, var3);
      return new Java.CatchParameter(var3, hasAccessModifier(var1, "final"), (Java.ReferenceType[])var2.toArray(new Java.ReferenceType[var2.size()]), var4);
   }

   int parseBracketsOpt() throws CompileException, IOException {
      int var1;
      for (var1 = 0; this.peek("[") && this.peekNextButOne("]"); var1++) {
         this.read();
         this.read();
      }

      return var1;
   }

   public Java.Block parseMethodBody() throws CompileException, IOException {
      return this.parseBlock();
   }

   public Java.Block parseBlock() throws CompileException, IOException {
      this.read("{");
      Java.Block var1 = new Java.Block(this.location());
      var1.addStatements(this.parseBlockStatements());
      this.read("}");
      return var1;
   }

   public List<Java.BlockStatement> parseBlockStatements() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();

      while (!this.peek("}") && !this.peek("case") && !this.peek("default") && !this.peek(TokenType.END_OF_INPUT)) {
         var1.add(this.parseBlockStatement());
      }

      return var1;
   }

   public Java.BlockStatement parseBlockStatement() throws CompileException, IOException {
      if ((!this.peek(TokenType.IDENTIFIER) || !this.peekNextButOne(":"))
         && this.peek("if", "for", "while", "do", "try", "switch", "synchronized", "return", "throw", "break", "continue", "assert") == -1
         && this.peek("{", ";") == -1) {
         if (this.peekRead("class")) {
            String var5 = this.doc();
            if (var5 == null) {
               this.warning("LCDCM", "Local class doc comment missing", this.location());
            }

            Java.LocalClassDeclaration var6 = (Java.LocalClassDeclaration)this.parseClassDeclarationRest(
               var5, new Java.Modifier[0], Parser.ClassDeclarationContext.BLOCK
            );
            return new Java.LocalClassDeclarationStatement(var6);
         } else {
            if (this.peek("final", "@") != -1) {
               Java.LocalVariableDeclarationStatement var4 = new Java.LocalVariableDeclarationStatement(
                  this.location(), this.variableModifiers(this.parseModifiers()), this.parseType(), this.parseVariableDeclarators()
               );
               this.read(";");
               return var4;
            }

            Java.Atom var1 = this.parseExpressionOrType();
            if (this.peekRead(";")) {
               return new Java.ExpressionStatement(var1.toRvalueOrCompileException());
            }

            Java.Type var2 = var1.toTypeOrCompileException();

            for (int var3 = this.parseBracketsOpt(); var3 > 0; var3--) {
               var2 = new Java.ArrayType(var2);
            }

            Java.LocalVariableDeclarationStatement var7 = new Java.LocalVariableDeclarationStatement(
               var1.getLocation(), new Java.Modifier[0], var2, this.parseVariableDeclarators()
            );
            this.read(";");
            return var7;
         }
      } else {
         return this.parseStatement();
      }
   }

   public Java.VariableDeclarator[] parseVariableDeclarators() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();

      do {
         Java.VariableDeclarator var2 = this.parseVariableDeclarator();
         this.verifyIdentifierIsConventionalLocalVariableOrParameterName(var2.name, var2.getLocation());
         var1.add(var2);
      } while (this.peekRead(","));

      return var1.toArray(new Java.VariableDeclarator[var1.size()]);
   }

   public Java.VariableDeclarator[] parseFieldDeclarationRest(String var1) throws CompileException, IOException {
      ArrayList var2 = new ArrayList();
      Java.VariableDeclarator var3 = this.parseVariableDeclaratorRest(var1);
      this.verifyIdentifierIsConventionalFieldName(var3.name, var3.getLocation());
      var2.add(var3);

      while (this.peekRead(",")) {
         var3 = this.parseVariableDeclarator();
         this.verifyIdentifierIsConventionalFieldName(var3.name, var3.getLocation());
         var2.add(var3);
      }

      return var2.toArray(new Java.VariableDeclarator[var2.size()]);
   }

   public Java.VariableDeclarator parseVariableDeclarator() throws CompileException, IOException {
      return this.parseVariableDeclaratorRest(this.read(TokenType.IDENTIFIER));
   }

   public Java.VariableDeclarator parseVariableDeclaratorRest(String var1) throws CompileException, IOException {
      Location var2 = this.location();
      int var3 = this.parseBracketsOpt();
      Java.ArrayInitializerOrRvalue var4 = this.peekRead("=") ? this.parseVariableInitializer() : null;
      return new Java.VariableDeclarator(var2, var1, var3, var4);
   }

   public Java.Statement parseStatement() throws CompileException, IOException {
      if (this.peek(TokenType.IDENTIFIER) && this.peekNextButOne(":")) {
         return this.parseLabeledStatement();
      } else {
         return this.peek("{")
            ? this.parseBlock()
            : (
               this.peek("if")
                  ? this.parseIfStatement()
                  : (
                     this.peek("for")
                        ? this.parseForStatement()
                        : (
                           this.peek("while")
                              ? this.parseWhileStatement()
                              : (
                                 this.peek("do")
                                    ? this.parseDoStatement()
                                    : (
                                       this.peek("try")
                                          ? this.parseTryStatement()
                                          : (
                                             this.peek("switch")
                                                ? this.parseSwitchStatement()
                                                : (
                                                   this.peek("synchronized")
                                                      ? this.parseSynchronizedStatement()
                                                      : (
                                                         this.peek("return")
                                                            ? this.parseReturnStatement()
                                                            : (
                                                               this.peek("throw")
                                                                  ? this.parseThrowStatement()
                                                                  : (
                                                                     this.peek("break")
                                                                        ? this.parseBreakStatement()
                                                                        : (
                                                                           this.peek("continue")
                                                                              ? this.parseContinueStatement()
                                                                              : (
                                                                                 this.peek("assert")
                                                                                    ? this.parseAssertStatement()
                                                                                    : (
                                                                                       this.peek(";")
                                                                                          ? this.parseEmptyStatement()
                                                                                          : this.parseExpressionStatement()
                                                                                    )
                                                                              )
                                                                        )
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
      }
   }

   public Java.Statement parseLabeledStatement() throws CompileException, IOException {
      String var1 = this.read(TokenType.IDENTIFIER);
      this.read(":");
      return new Java.LabeledStatement(this.location(), var1, this.parseStatement());
   }

   public Java.Statement parseIfStatement() throws CompileException, IOException {
      this.read("if");
      Location var1 = this.location();
      this.read("(");
      Java.Rvalue var2 = this.parseExpression();
      this.read(")");
      Java.Statement var3 = this.parseStatement();
      Java.Statement var4 = this.peekRead("else") ? this.parseStatement() : null;
      return new Java.IfStatement(var1, var2, var3, var4);
   }

   public Java.Statement parseForStatement() throws CompileException, IOException {
      this.read("for");
      Location var1 = this.location();
      this.read("(");
      Java.Statement var2 = null;
      if (!this.peek(";")) {
         if (this.peek("final", "@", "byte", "short", "char", "int", "long", "float", "double", "boolean") != -1) {
            Java.Modifier[] var3 = this.parseModifiers();
            Java.Type var4 = this.parseType();
            if (this.peek(TokenType.IDENTIFIER) && this.peekNextButOne(":")) {
               String var5 = this.read(TokenType.IDENTIFIER);
               Location var6 = this.location();
               this.read(":");
               Java.Rvalue var7 = this.parseExpression();
               this.read(")");
               return new Java.ForEachStatement(var1, new Java.FunctionDeclarator.FormalParameter(var6, var3, var4, var5), var7, this.parseStatement());
            }

            var2 = new Java.LocalVariableDeclarationStatement(this.location(), this.variableModifiers(var3), var4, this.parseVariableDeclarators());
         } else {
            Java.Atom var8 = this.parseExpressionOrType();
            if (this.peek(TokenType.IDENTIFIER)) {
               if (this.peekNextButOne(":")) {
                  String var10 = this.read(TokenType.IDENTIFIER);
                  Location var13 = this.location();
                  this.read(":");
                  Java.Rvalue var15 = this.parseExpression();
                  this.read(")");
                  return new Java.ForEachStatement(
                     var1,
                     new Java.FunctionDeclarator.FormalParameter(var13, new Java.Modifier[0], var8.toTypeOrCompileException(), var10),
                     var15,
                     this.parseStatement()
                  );
               }

               var2 = new Java.LocalVariableDeclarationStatement(
                  this.location(), new Java.Modifier[0], var8.toTypeOrCompileException(), this.parseVariableDeclarators()
               );
            } else if (!this.peekRead(",")) {
               var2 = new Java.ExpressionStatement(var8.toRvalueOrCompileException());
            } else {
               ArrayList var11 = new ArrayList();
               var11.add(new Java.ExpressionStatement(var8.toRvalueOrCompileException()));

               do {
                  var11.add(new Java.ExpressionStatement(this.parseExpression()));
               } while (this.peekRead(","));

               Java.Block var14 = new Java.Block(var8.getLocation());
               var14.addStatements(var11);
               var2 = var14;
            }
         }
      }

      this.read(";");
      Java.Rvalue var9 = this.peek(";") ? null : this.parseExpression();
      this.read(";");
      Java.Rvalue[] var12 = null;
      if (!this.peek(")")) {
         var12 = this.parseExpressionList();
      }

      this.read(")");
      return new Java.ForStatement(var1, var2, var9, var12, this.parseStatement());
   }

   public Java.Statement parseWhileStatement() throws CompileException, IOException {
      this.read("while");
      Location var1 = this.location();
      this.read("(");
      Java.Rvalue var2 = this.parseExpression();
      this.read(")");
      return new Java.WhileStatement(var1, var2, this.parseStatement());
   }

   public Java.Statement parseDoStatement() throws CompileException, IOException {
      this.read("do");
      Location var1 = this.location();
      Java.Statement var2 = this.parseStatement();
      this.read("while");
      this.read("(");
      Java.Rvalue var3 = this.parseExpression();
      this.read(")");
      this.read(";");
      return new Java.DoStatement(var1, var2, var3);
   }

   public Java.Statement parseTryStatement() throws CompileException, IOException {
      this.read("try");
      Location var1 = this.location();
      ArrayList var2 = new ArrayList();
      if (this.peekRead("(")) {
         var2.add(this.parseResource());

         label45:
         while (true) {
            switch (this.read(";", ")")) {
               case 0:
                  if (!this.peekRead(")")) {
                     var2.add(this.parseResource());
                     break;
                  }
               case 1:
                  break label45;
               default:
                  throw new AssertionError();
            }
         }
      }

      Java.Block var3 = this.parseBlock();
      ArrayList var4 = new ArrayList();

      while (this.peekRead("catch")) {
         Location var5 = this.location();
         this.read("(");
         Java.CatchParameter var6 = this.parseCatchParameter();
         this.read(")");
         var4.add(new Java.CatchClause(var5, var6, this.parseBlock()));
      }

      Java.Block var7 = this.peekRead("finally") ? this.parseBlock() : null;
      if (var2.isEmpty() && var4.isEmpty() && var7 == null) {
         throw this.compileException("\"try\" statement must have at least one resource, \"catch\" clause or \"finally\" clause");
      } else {
         return new Java.TryStatement(var1, var2, var3, var4, var7);
      }
   }

   private Java.TryStatement.Resource parseResource() throws CompileException, IOException {
      Location var1 = this.location();
      Java.Modifier[] var2 = this.parseModifiers();
      Java.Atom var3 = this.parseExpressionOrType();
      if (var2.length <= 0 && !this.peek(TokenType.IDENTIFIER)) {
         Java.Rvalue var4 = var3.toRvalueOrCompileException();
         if (!(var4 instanceof Java.FieldAccess)) {
            this.compileException("Rvalue " + var4.getClass().getSimpleName() + " disallowed as a resource");
         }

         return new Java.TryStatement.VariableAccessResource(var1, var4);
      } else if (hasAccessModifier(var2, "default")) {
         throw this.compileException("Modifier \"default\" not allowed on resource");
      } else {
         return new Java.TryStatement.LocalVariableDeclaratorResource(
            var1, this.variableModifiers(var2), var3.toTypeOrCompileException(), this.parseVariableDeclarator()
         );
      }
   }

   public Java.Statement parseSwitchStatement() throws CompileException, IOException {
      this.read("switch");
      Location var1 = this.location();
      this.read("(");
      Java.Rvalue var2 = this.parseExpression();
      this.read(")");
      this.read("{");
      ArrayList var3 = new ArrayList();

      while (!this.peekRead("}")) {
         Location var4 = this.location();
         boolean var5 = false;
         ArrayList var6 = new ArrayList();

         do {
            if (this.peekRead("case")) {
               var6.add(this.parseExpression());
            } else {
               if (!this.peekRead("default")) {
                  throw this.compileException("\"case\" or \"default\" expected");
               }

               if (var5) {
                  throw this.compileException("Duplicate \"default\" label");
               }

               var5 = true;
            }

            this.read(":");
         } while (this.peek("case", "default") != -1);

         Java.SwitchStatement.SwitchBlockStatementGroup var7 = new Java.SwitchStatement.SwitchBlockStatementGroup(var4, var6, var5, this.parseBlockStatements());
         var3.add(var7);
      }

      return new Java.SwitchStatement(var1, var2, var3);
   }

   public Java.Statement parseSynchronizedStatement() throws CompileException, IOException {
      this.read("synchronized");
      Location var1 = this.location();
      this.read("(");
      Java.Rvalue var2 = this.parseExpression();
      this.read(")");
      return new Java.SynchronizedStatement(var1, var2, this.parseBlock());
   }

   public Java.Statement parseReturnStatement() throws CompileException, IOException {
      this.read("return");
      Location var1 = this.location();
      Java.Rvalue var2 = this.peek(";") ? null : this.parseExpression();
      this.read(";");
      return new Java.ReturnStatement(var1, var2);
   }

   public Java.Statement parseThrowStatement() throws CompileException, IOException {
      this.read("throw");
      Location var1 = this.location();
      Java.Rvalue var2 = this.parseExpression();
      this.read(";");
      return new Java.ThrowStatement(var1, var2);
   }

   public Java.Statement parseBreakStatement() throws CompileException, IOException {
      this.read("break");
      Location var1 = this.location();
      String var2 = null;
      if (this.peek(TokenType.IDENTIFIER)) {
         var2 = this.read(TokenType.IDENTIFIER);
      }

      this.read(";");
      return new Java.BreakStatement(var1, var2);
   }

   public Java.Statement parseContinueStatement() throws CompileException, IOException {
      this.read("continue");
      Location var1 = this.location();
      String var2 = this.peekRead(TokenType.IDENTIFIER);
      this.read(";");
      return new Java.ContinueStatement(var1, var2);
   }

   public Java.Statement parseAssertStatement() throws CompileException, IOException {
      this.read("assert");
      Location var1 = this.location();
      Java.Rvalue var2 = this.parseExpression();
      Java.Rvalue var3 = this.peekRead(":") ? this.parseExpression() : null;
      this.read(";");
      return new Java.AssertStatement(var1, var2, var3);
   }

   public Java.Statement parseEmptyStatement() throws CompileException, IOException {
      this.read(";");
      Location var1 = this.location();
      return new Java.EmptyStatement(var1);
   }

   public Java.Rvalue[] parseExpressionList() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();

      do {
         var1.add(this.parseExpression());
      } while (this.peekRead(","));

      return var1.toArray(new Java.Rvalue[var1.size()]);
   }

   public Java.Type parseType() throws CompileException, IOException {
      Java.Type var1;
      switch (this.peekRead("byte", "short", "char", "int", "long", "float", "double", "boolean")) {
         case -1:
            var1 = this.parseReferenceType();
            break;
         case 0:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.BYTE);
            break;
         case 1:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.SHORT);
            break;
         case 2:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.CHAR);
            break;
         case 3:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.INT);
            break;
         case 4:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.LONG);
            break;
         case 5:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.FLOAT);
            break;
         case 6:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.DOUBLE);
            break;
         case 7:
            var1 = new Java.PrimitiveType(this.location(), Java.Primitive.BOOLEAN);
            break;
         default:
            throw new AssertionError();
      }

      for (int var2 = this.parseBracketsOpt(); var2 > 0; var2--) {
         var1 = new Java.ArrayType(var1);
      }

      return var1;
   }

   public Java.ReferenceType parseReferenceType() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();

      while (this.peek("@")) {
         var1.add(this.parseAnnotation());
      }

      return new Java.ReferenceType(
         this.location(), var1.toArray(new Java.Annotation[var1.size()]), this.parseQualifiedIdentifier(), this.parseTypeArgumentsOpt()
      );
   }

   @Nullable
   private Java.TypeParameter[] parseTypeParametersOpt() throws CompileException, IOException {
      if (!this.peekRead("<")) {
         return null;
      }

      ArrayList var1 = new ArrayList();
      var1.add(this.parseTypeParameter());

      while (this.read(",", ">") == 0) {
         var1.add(this.parseTypeParameter());
      }

      return var1.toArray(new Java.TypeParameter[var1.size()]);
   }

   private Java.TypeParameter parseTypeParameter() throws CompileException, IOException {
      String var1 = this.read(TokenType.IDENTIFIER);
      if (!this.peekRead("extends")) {
         return new Java.TypeParameter(var1, null);
      }

      ArrayList var2 = new ArrayList();
      var2.add(this.parseReferenceType());

      while (this.peekRead("&")) {
         this.parseReferenceType();
      }

      return new Java.TypeParameter(var1, var2.toArray(new Java.ReferenceType[var2.size()]));
   }

   @Nullable
   private Java.TypeArgument[] parseTypeArgumentsOpt() throws CompileException, IOException {
      if (!this.peekRead("<")) {
         return null;
      }

      if (this.peekRead(">")) {
         return new Java.TypeArgument[0];
      }

      ArrayList var1 = new ArrayList();
      var1.add(this.parseTypeArgument());

      while (this.read(">", ",") == 1) {
         var1.add(this.parseTypeArgument());
      }

      return var1.toArray(new Java.TypeArgument[var1.size()]);
   }

   private Java.TypeArgument parseTypeArgument() throws CompileException, IOException {
      if (this.peekRead("?")) {
         return this.peekRead("extends")
            ? new Java.Wildcard(1, this.parseReferenceType())
            : (this.peekRead("super") ? new Java.Wildcard(2, this.parseReferenceType()) : new Java.Wildcard());
      }

      Java.Type var1 = this.parseType();

      for (int var2 = this.parseBracketsOpt(); var2 > 0; var2--) {
         var1 = new Java.ArrayType(var1);
      }

      if (!(var1 instanceof Java.TypeArgument)) {
         throw this.compileException("'" + var1 + "' is not a valid type argument");
      } else {
         return (Java.TypeArgument)var1;
      }
   }

   public Java.ReferenceType[] parseReferenceTypeList() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();
      var1.add(this.parseReferenceType());

      while (this.peekRead(",")) {
         var1.add(this.parseReferenceType());
      }

      return var1.toArray(new Java.ReferenceType[var1.size()]);
   }

   public Java.Rvalue parseExpression() throws CompileException, IOException {
      return this.peek(TokenType.IDENTIFIER) && this.peekNextButOne("->")
         ? this.parseLambdaExpression()
         : this.parseAssignmentExpression().toRvalueOrCompileException();
   }

   public Java.Atom parseExpressionOrType() throws CompileException, IOException {
      if (this.peek(TokenType.IDENTIFIER) && this.peekNextButOne("->")) {
         return this.parseLambdaExpression();
      }

      this.preferParametrizedTypes = true;

      try {
         return this.parseAssignmentExpression();
      } finally {
         this.preferParametrizedTypes = false;
      }
   }

   public Java.Atom parseAssignmentExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseConditionalExpression();
      if (this.peek("=", "+=", "-=", "*=", "/=", "&=", "|=", "^=", "%=", "<<=", ">>=", ">>>=") != -1) {
         Java.Lvalue var2 = var1.toLvalueOrCompileException();
         Location var3 = this.location();
         String var4 = this.read(TokenType.OPERATOR);
         Java.Rvalue var5 = this.parseAssignmentExpression().toRvalueOrCompileException();
         return new Java.Assignment(var3, var2, var4, var5);
      } else {
         return var1;
      }
   }

   public Java.Atom parseConditionalExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseConditionalOrExpression();
      if (!this.peekRead("?")) {
         return var1;
      }

      Location var2 = this.location();
      Java.Rvalue var3 = var1.toRvalueOrCompileException();
      Java.Rvalue var4 = this.parseExpression();
      this.read(":");
      Java.Rvalue var5 = this.parseConditionalExpression().toRvalueOrCompileException();
      return new Java.ConditionalExpression(var2, var3, var4, var5);
   }

   public Java.Atom parseConditionalOrExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseConditionalAndExpression();

      while (this.peekRead("||")) {
         Location var2 = this.location();
         var1 = new Java.BinaryOperation(var2, var1.toRvalueOrCompileException(), "||", this.parseConditionalAndExpression().toRvalueOrCompileException());
      }

      return var1;
   }

   public Java.Atom parseConditionalAndExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseInclusiveOrExpression();

      while (this.peekRead("&&")) {
         Location var2 = this.location();
         var1 = new Java.BinaryOperation(var2, var1.toRvalueOrCompileException(), "&&", this.parseInclusiveOrExpression().toRvalueOrCompileException());
      }

      return var1;
   }

   public Java.Atom parseInclusiveOrExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseExclusiveOrExpression();

      while (this.peekRead("|")) {
         Location var2 = this.location();
         var1 = new Java.BinaryOperation(var2, var1.toRvalueOrCompileException(), "|", this.parseExclusiveOrExpression().toRvalueOrCompileException());
      }

      return var1;
   }

   public Java.Atom parseExclusiveOrExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseAndExpression();

      while (this.peekRead("^")) {
         Location var2 = this.location();
         var1 = new Java.BinaryOperation(var2, var1.toRvalueOrCompileException(), "^", this.parseAndExpression().toRvalueOrCompileException());
      }

      return var1;
   }

   public Java.Atom parseAndExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseEqualityExpression();

      while (this.peekRead("&")) {
         Location var2 = this.location();
         var1 = new Java.BinaryOperation(var2, var1.toRvalueOrCompileException(), "&", this.parseEqualityExpression().toRvalueOrCompileException());
      }

      return var1;
   }

   public Java.Atom parseEqualityExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseRelationalExpression();

      while (this.peek("==", "!=") != -1) {
         var1 = new Java.BinaryOperation(
            this.location(), var1.toRvalueOrCompileException(), this.read().value, this.parseRelationalExpression().toRvalueOrCompileException()
         );
      }

      return var1;
   }

   public Java.Atom parseRelationalExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseShiftExpression();

      while (true) {
         while (!this.peekRead("instanceof")) {
            if (this.peek("<", ">", "<=", ">=") == -1) {
               return var1;
            }

            if (this.preferParametrizedTypes && var1 instanceof Java.AmbiguousName && this.peek("<") && this.peekNextButOne("?")) {
               return new Java.ReferenceType(this.location(), new Java.Annotation[0], ((Java.AmbiguousName)var1).identifiers, this.parseTypeArgumentsOpt());
            }

            String var2 = this.read().value;
            Java.Atom var3 = this.parseShiftExpression();
            if (this.preferParametrizedTypes
               && "<".equals(var2)
               && this.peek("<", ">", ",") != -1
               && var1 instanceof Java.AmbiguousName
               && var3.toType() != null) {
               String[] var4 = ((Java.AmbiguousName)var1).identifiers;
               Java.TypeArgument[] var5 = this.parseTypeArgumentsOpt();
               Java.Type var7 = var3.toTypeOrCompileException();
               Java.Type var6;
               if (var7 instanceof Java.ArrayType && var5 == null) {
                  var6 = (Java.ArrayType)var7;
               } else {
                  if (!(var7 instanceof Java.ReferenceType)) {
                     throw this.compileException("'" + var7 + "' is not a valid type argument");
                  }

                  Java.ReferenceType var8 = (Java.ReferenceType)var7;
                  if (var5 == null) {
                     var6 = var8;
                  } else {
                     var6 = new Java.ReferenceType(var8.getLocation(), var8.annotations, var8.identifiers, var5);
                  }
               }

               ArrayList var10 = new ArrayList();
               var10.add(var6);

               while (this.read(">", ",") == 1) {
                  var10.add(this.parseTypeArgument());
               }

               return new Java.ReferenceType(this.location(), new Java.Annotation[0], var4, var10.toArray(new Java.TypeArgument[var10.size()]));
            }

            var1 = new Java.BinaryOperation(this.location(), var1.toRvalueOrCompileException(), var2, var3.toRvalueOrCompileException());
         }

         Location var9 = this.location();
         var1 = new Java.Instanceof(var9, var1.toRvalueOrCompileException(), this.parseType());
      }
   }

   public Java.Atom parseShiftExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseAdditiveExpression();

      while (this.peek("<<", ">>", ">>>") != -1) {
         var1 = new Java.BinaryOperation(
            this.location(), var1.toRvalueOrCompileException(), this.read().value, this.parseAdditiveExpression().toRvalueOrCompileException()
         );
      }

      return var1;
   }

   public Java.Atom parseAdditiveExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseMultiplicativeExpression();

      while (this.peek("+", "-") != -1) {
         var1 = new Java.BinaryOperation(
            this.location(), var1.toRvalueOrCompileException(), this.read().value, this.parseMultiplicativeExpression().toRvalueOrCompileException()
         );
      }

      return var1;
   }

   public Java.Atom parseMultiplicativeExpression() throws CompileException, IOException {
      Java.Atom var1 = this.parseUnaryExpression();

      while (this.peek("*", "/", "%") != -1) {
         var1 = new Java.BinaryOperation(
            this.location(), var1.toRvalueOrCompileException(), this.read().value, this.parseUnaryExpression().toRvalueOrCompileException()
         );
      }

      return var1;
   }

   public Java.Atom parseUnaryExpression() throws CompileException, IOException {
      if (this.peek("++", "--") != -1) {
         return new Java.Crement(this.location(), this.read().value, this.parseUnaryExpression().toLvalueOrCompileException());
      }

      if (this.peek("+", "-", "~", "!") != -1) {
         return new Java.UnaryOperation(this.location(), this.read().value, this.parseUnaryExpression().toRvalueOrCompileException());
      }

      Java.Atom var1 = this.parsePrimary();

      while (this.peek(".", "[") != -1) {
         var1 = this.parseSelector(var1);
      }

      if (this.peekRead("::")) {
         if (var1 instanceof Java.ArrayType) {
            this.read("new");
            return new Java.ArrayCreationReference(this.location(), (Java.ArrayType)var1);
         }

         Java.TypeArgument[] var2 = this.parseTypeArgumentsOpt();
         switch (this.peek(TokenType.KEYWORD, TokenType.IDENTIFIER)) {
            case 0:
               this.read("new");
               return new Java.ClassInstanceCreationReference(this.location(), var1.toTypeOrCompileException(), var2);
            case 1:
               return new Java.MethodReference(this.location(), var1, this.read(TokenType.IDENTIFIER));
            default:
               throw new AssertionError(this.peek());
         }
      } else {
         while (this.peek("++", "--") != -1) {
            var1 = new Java.Crement(this.location(), var1.toLvalueOrCompileException(), this.read().value);
         }

         return var1;
      }
   }

   public Java.Atom parsePrimary() throws CompileException, IOException {
      if (this.peekRead("(")) {
         if (this.peek("boolean", "char", "byte", "short", "int", "long", "float", "double") != -1 && !this.peekNextButOne(TokenType.IDENTIFIER)) {
            Java.Type var12 = this.parseType();
            int var18 = this.parseBracketsOpt();
            this.read(")");

            for (int var25 = 0; var25 < var18; var25++) {
               var12 = new Java.ArrayType(var12);
            }

            return new Java.Cast(this.location(), var12, this.parseUnaryExpression().toRvalueOrCompileException());
         } else {
            if (this.peekRead(")")) {
               Java.FormalLambdaParameters var11 = new Java.FormalLambdaParameters(new Java.FunctionDeclarator.FormalParameters(this.location()));
               Location var17 = this.location();
               this.read("->");
               return new Java.LambdaExpression(var17, var11, this.parseLambdaBody());
            }

            Java.Atom var10;
            if (this.peek(TokenType.IDENTIFIER) && (this.peekNextButOne(",") || this.peekNextButOne(")"))) {
               ArrayList var22 = new ArrayList();
               var22.add(this.read(TokenType.IDENTIFIER));

               while (this.peekRead(",")) {
                  var22.add(this.read(TokenType.IDENTIFIER));
               }

               String[] var15 = var22.toArray(new String[var22.size()]);
               Location var23 = this.location();
               if (this.peek(")") && this.peekNextButOne("->")) {
                  this.read();
                  this.read();
                  return new Java.LambdaExpression(var23, new Java.InferredLambdaParameters(var15), this.parseLambdaBody());
               }

               if (var15.length != 1) {
                  throw this.compileException("Lambda expected");
               }

               var10 = new Java.AmbiguousName(var23, new String[]{var15[0]});
            } else {
               var10 = this.parseExpressionOrType();
            }

            if (this.peek(TokenType.IDENTIFIER)) {
               Java.FunctionDeclarator.FormalParameters var16 = this.parseFormalParameterListRest(var10.toTypeOrCompileException());
               this.read(")");
               Java.FormalLambdaParameters var24 = new Java.FormalLambdaParameters(var16);
               Location var28 = this.location();
               this.read("->");
               return new Java.LambdaExpression(var28, var24, this.parseLambdaBody());
            } else {
               this.read(")");
               return !this.peekLiteral() && !this.peek(TokenType.IDENTIFIER) && this.peek("(", "~", "!") == -1 && this.peek("this", "super", "new") == -1
                  ? new Java.ParenthesizedExpression(var10.getLocation(), var10.toRvalueOrCompileException())
                  : new Java.Cast(this.location(), var10.toTypeOrCompileException(), this.parseUnaryExpression().toRvalueOrCompileException());
            }
         }
      } else {
         if (this.peekLiteral()) {
            return this.parseLiteral();
         }

         if (this.peek(TokenType.IDENTIFIER)) {
            String[] var9 = this.parseQualifiedIdentifier();
            if (this.peek("(")) {
               return new Java.MethodInvocation(
                  this.location(),
                  var9.length == 1 ? null : new Java.AmbiguousName(this.location(), var9, var9.length - 1),
                  var9[var9.length - 1],
                  this.parseArguments()
               );
            }

            if (this.peek("[") && this.peekNextButOne("]")) {
               Java.Type var14 = new Java.ReferenceType(this.location(), new Java.Annotation[0], var9, null);
               int var21 = this.parseBracketsOpt();

               for (int var26 = 0; var26 < var21; var26++) {
                  var14 = new Java.ArrayType(var14);
               }

               if (this.peek(".") && this.peekNextButOne("class")) {
                  this.read();
                  Location var27 = this.location();
                  this.read();
                  return new Java.ClassLiteral(var27, var14);
               } else {
                  return var14;
               }
            } else {
               return new Java.AmbiguousName(this.location(), var9);
            }
         } else {
            if (this.peekRead("this")) {
               Location var8 = this.location();
               return this.peek("(") ? new Java.AlternateConstructorInvocation(var8, this.parseArguments()) : new Java.ThisReference(var8);
            }

            if (this.peekRead("super")) {
               if (this.peek("(")) {
                  return new Java.SuperConstructorInvocation(this.location(), (Java.Rvalue)null, this.parseArguments());
               }

               this.read(".");
               String var7 = this.read(TokenType.IDENTIFIER);
               return this.peek("(")
                  ? new Java.SuperclassMethodInvocation(this.location(), var7, this.parseArguments())
                  : new Java.SuperclassFieldAccessExpression(this.location(), (Java.Type)null, var7);
            } else if (this.peekRead("new")) {
               Location var6 = this.location();
               Java.Type var13 = this.parseType();
               if (var13 instanceof Java.ArrayType) {
                  return new Java.NewInitializedArray(var6, (Java.ArrayType)var13, this.parseArrayInitializer());
               }

               if (var13 instanceof Java.ReferenceType && this.peek("(")) {
                  Java.Rvalue[] var20 = this.parseArguments();
                  if (this.peek("{")) {
                     Java.AnonymousClassDeclaration var4 = new Java.AnonymousClassDeclaration(this.location(), var13);
                     this.parseClassBody(var4);
                     return new Java.NewAnonymousClassInstance(var6, (Java.Rvalue)null, var4, var20);
                  } else {
                     return new Java.NewClassInstance(var6, (Java.Rvalue)null, var13, var20);
                  }
               } else {
                  return new Java.NewArray(var6, var13, this.parseDimExprs(), this.parseBracketsOpt());
               }
            } else if (this.peek("boolean", "char", "byte", "short", "int", "long", "float", "double") == -1) {
               if (this.peekRead("void")) {
                  if (this.peek(".") && this.peekNextButOne("class")) {
                     this.read();
                     Location var5 = this.location();
                     this.read();
                     return new Java.ClassLiteral(var5, new Java.PrimitiveType(var5, Java.Primitive.VOID));
                  } else {
                     throw this.compileException("\"void\" encountered in wrong context");
                  }
               } else {
                  throw this.compileException("Unexpected token \"" + this.read().value + "\" in primary");
               }
            } else {
               Java.Type var1 = this.parseType();
               int var2 = this.parseBracketsOpt();

               for (int var3 = 0; var3 < var2; var3++) {
                  var1 = new Java.ArrayType(var1);
               }

               if (this.peek(".") && this.peekNextButOne("class")) {
                  this.read();
                  Location var19 = this.location();
                  this.read();
                  return new Java.ClassLiteral(var19, var1);
               } else {
                  return var1;
               }
            }
         }
      }
   }

   public Java.Atom parseSelector(Java.Atom var1) throws CompileException, IOException {
      if (this.peekRead(".")) {
         this.parseTypeArgumentsOpt();
         if (this.peek().type == TokenType.IDENTIFIER) {
            String var12 = this.read(TokenType.IDENTIFIER);
            return this.peek("(")
               ? new Java.MethodInvocation(this.location(), var1.toRvalueOrCompileException(), var12, this.parseArguments())
               : new Java.FieldAccessExpression(this.location(), var1.toRvalueOrCompileException(), var12);
         }

         if (this.peekRead("this")) {
            Location var11 = this.location();
            return new Java.QualifiedThisReference(var11, var1.toTypeOrCompileException());
         }

         if (this.peekRead("super")) {
            Location var10 = this.location();
            if (this.peek("(")) {
               return new Java.SuperConstructorInvocation(var10, var1.toRvalueOrCompileException(), this.parseArguments());
            } else {
               this.read(".");
               String var14 = this.read(TokenType.IDENTIFIER);
               if (this.peek("(")) {
                  throw this.compileException("Qualified superclass method invocation NYI");
               } else {
                  return new Java.SuperclassFieldAccessExpression(var10, var1.toTypeOrCompileException(), var14);
               }
            }
         } else if (this.peekRead("new")) {
            Java.Rvalue var9 = var1.toRvalueOrCompileException();
            Location var13 = this.location();
            String var4 = this.read(TokenType.IDENTIFIER);
            Java.RvalueMemberType var5 = new Java.RvalueMemberType(var13, var9, var4);
            Java.Rvalue[] var6 = this.parseArguments();
            if (this.peek("{")) {
               Java.AnonymousClassDeclaration var7 = new Java.AnonymousClassDeclaration(this.location(), var5);
               this.parseClassBody(var7);
               return new Java.NewAnonymousClassInstance(var13, var9, var7, var6);
            } else {
               return new Java.NewClassInstance(var13, var9, var5, var6);
            }
         } else if (this.peekRead("class")) {
            Location var8 = this.location();
            return new Java.ClassLiteral(var8, var1.toTypeOrCompileException());
         } else {
            throw this.compileException("Unexpected selector '" + this.peek().value + "' after \".\"");
         }
      } else if (this.peekRead("[")) {
         Location var2 = this.location();
         Java.Rvalue var3 = this.parseExpression();
         this.read("]");
         return new Java.ArrayAccessExpression(var2, var1.toRvalueOrCompileException(), var3);
      } else {
         throw this.compileException("Unexpected token '" + this.peek().value + "' in selector");
      }
   }

   public Java.Rvalue[] parseDimExprs() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();
      var1.add(this.parseDimExpr());

      while (this.peek("[") && !this.peekNextButOne("]")) {
         var1.add(this.parseDimExpr());
      }

      return var1.toArray(new Java.Rvalue[var1.size()]);
   }

   public Java.Rvalue parseDimExpr() throws CompileException, IOException {
      this.read("[");
      Java.Rvalue var1 = this.parseExpression();
      this.read("]");
      return var1;
   }

   public Java.Rvalue[] parseArguments() throws CompileException, IOException {
      this.read("(");
      if (this.peekRead(")")) {
         return new Java.Rvalue[0];
      }

      Java.Rvalue[] var1 = this.parseArgumentList();
      this.read(")");
      return var1;
   }

   public Java.Rvalue[] parseArgumentList() throws CompileException, IOException {
      ArrayList var1 = new ArrayList();

      do {
         var1.add(this.parseExpression());
      } while (this.peekRead(","));

      return var1.toArray(new Java.Rvalue[var1.size()]);
   }

   public Java.Rvalue parseLiteral() throws CompileException, IOException {
      Token var1 = this.read();
      switch (var1.type) {
         case INTEGER_LITERAL:
            return new Java.IntegerLiteral(var1.getLocation(), var1.value);
         case FLOATING_POINT_LITERAL:
            return new Java.FloatingPointLiteral(var1.getLocation(), var1.value);
         case BOOLEAN_LITERAL:
            return new Java.BooleanLiteral(var1.getLocation(), var1.value);
         case CHARACTER_LITERAL:
            return new Java.CharacterLiteral(var1.getLocation(), var1.value);
         case STRING_LITERAL:
            return new Java.StringLiteral(var1.getLocation(), var1.value);
         case TEXT_BLOCK:
            return new Java.TextBlock(var1.getLocation(), var1.value);
         case NULL_LITERAL:
            return new Java.NullLiteral(var1.getLocation());
         default:
            throw this.compileException("Literal expected");
      }
   }

   private Java.LambdaExpression parseLambdaExpression() throws CompileException, IOException {
      Java.LambdaParameters var1 = this.parseLambdaParameters();
      Location var2 = this.location();
      this.read("->");
      Java.LambdaBody var3 = this.parseLambdaBody();
      return new Java.LambdaExpression(var2, var1, var3);
   }

   private Java.LambdaParameters parseLambdaParameters() throws CompileException, IOException {
      String var1 = this.peekRead(TokenType.IDENTIFIER);
      if (var1 != null) {
         return new Java.IdentifierLambdaParameters(var1);
      }

      this.read("(");
      if (this.peekRead(")")) {
         return new Java.FormalLambdaParameters(new Java.FunctionDeclarator.FormalParameters(this.location()));
      }

      if (this.peek(TokenType.IDENTIFIER) && (this.peekNextButOne(",") || this.peekNextButOne(")"))) {
         ArrayList var3 = new ArrayList();
         var3.add(this.read(TokenType.IDENTIFIER));

         while (this.peekRead(",")) {
            var3.add(this.read(TokenType.IDENTIFIER));
         }

         this.read(")");
         return new Java.InferredLambdaParameters(var3.toArray(new String[var3.size()]));
      } else {
         Java.FunctionDeclarator.FormalParameters var2 = this.parseFormalParameterList();
         this.read(")");
         return new Java.FormalLambdaParameters(var2);
      }
   }

   private Java.LambdaBody parseLambdaBody() throws CompileException, IOException {
      return this.peek("{") ? new Java.BlockLambdaBody(this.parseBlock()) : new Java.ExpressionLambdaBody(this.parseExpression());
   }

   public Java.Statement parseExpressionStatement() throws CompileException, IOException {
      Java.Rvalue var1 = this.parseExpression();
      this.read(";");
      return new Java.ExpressionStatement(var1);
   }

   public Location location() {
      return this.tokenStream.location();
   }

   public Token peek() throws CompileException, IOException {
      return this.tokenStream.peek();
   }

   public Token read() throws CompileException, IOException {
      return this.tokenStream.read();
   }

   public boolean peek(String var1) throws CompileException, IOException {
      return this.tokenStream.peek(var1);
   }

   public int peek(String... var1) throws CompileException, IOException {
      return this.tokenStream.peek(var1);
   }

   public boolean peek(TokenType var1) throws CompileException, IOException {
      return this.tokenStream.peek(var1);
   }

   public int peek(TokenType... var1) throws CompileException, IOException {
      return this.tokenStream.peek(var1);
   }

   public Token peekNextButOne() throws CompileException, IOException {
      return this.tokenStream.peekNextButOne();
   }

   public boolean peekNextButOne(String var1) throws CompileException, IOException {
      return this.tokenStream.peekNextButOne(var1);
   }

   public boolean peekNextButOne(TokenType var1) throws CompileException, IOException {
      return this.tokenStream.peekNextButOne().type == var1;
   }

   public void read(String var1) throws CompileException, IOException {
      this.tokenStream.read(var1);
   }

   public int read(String... var1) throws CompileException, IOException {
      return this.tokenStream.read(var1);
   }

   public String read(TokenType var1) throws CompileException, IOException {
      return this.tokenStream.read(var1);
   }

   public boolean peekRead(String var1) throws CompileException, IOException {
      return this.tokenStream.peekRead(var1);
   }

   public int peekRead(String... var1) throws CompileException, IOException {
      return this.tokenStream.peekRead(var1);
   }

   @Nullable
   public String peekRead(TokenType var1) throws CompileException, IOException {
      return this.tokenStream.peekRead(var1);
   }

   private boolean peekLiteral() throws CompileException, IOException {
      return this.peek(
            TokenType.INTEGER_LITERAL,
            TokenType.FLOATING_POINT_LITERAL,
            TokenType.BOOLEAN_LITERAL,
            TokenType.CHARACTER_LITERAL,
            TokenType.STRING_LITERAL,
            TokenType.TEXT_BLOCK,
            TokenType.NULL_LITERAL
         )
         != -1;
   }

   private void verifyStringIsConventionalPackageName(String var1, Location var2) throws CompileException {
      if (!Character.isLowerCase(var1.charAt(0))) {
         this.warning("UPN", "Package name \"" + var1 + "\" does not begin with a lower-case letter (see JLS7 6.8.1)", var2);
      } else {
         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (!Character.isLowerCase(var4) && var4 != '_' && var4 != '.') {
               this.warning("PPN", "Poorly chosen package name \"" + var1 + "\" contains bad character '" + var4 + "'", var2);
               return;
            }
         }
      }
   }

   private void verifyIdentifierIsConventionalClassOrInterfaceName(String var1, Location var2) throws CompileException {
      if (!Character.isUpperCase(var1.charAt(0))) {
         this.warning("UCOIN1", "Class or interface name \"" + var1 + "\" does not begin with an upper-case letter (see JLS7 6.8.2)", var2);
      } else {
         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (!Character.isLetter(var4) && !Character.isDigit(var4)) {
               this.warning("UCOIN", "Class or interface name \"" + var1 + "\" contains unconventional character \"" + var4 + "\" (see JLS7 6.8.2)", var2);
               return;
            }
         }
      }
   }

   private void verifyIdentifierIsConventionalMethodName(String var1, Location var2) throws CompileException {
      if (!Character.isLowerCase(var1.charAt(0))) {
         this.warning("UMN1", "Method name \"" + var1 + "\" does not begin with a lower-case letter (see JLS7 6.8.3)", var2);
      } else {
         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (!Character.isLetter(var4) && !Character.isDigit(var4)) {
               this.warning("UMN", "Method name \"" + var1 + "\" contains unconventional character \"" + var4 + "\" (see JLS7 6.8.3)", var2);
               return;
            }
         }
      }
   }

   private void verifyIdentifierIsConventionalFieldName(String var1, Location var2) throws CompileException {
      if (Character.isUpperCase(var1.charAt(0))) {
         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (!Character.isUpperCase(var4) && !Character.isDigit(var4) && var4 != '_') {
               this.warning("UCN", "Constant name \"" + var1 + "\" contains unconventional character \"" + var4 + "\" (see JLS7 6.8.5)", var2);
               return;
            }
         }
      } else if (Character.isLowerCase(var1.charAt(0))) {
         for (int var5 = 0; var5 < var1.length(); var5++) {
            char var6 = var1.charAt(var5);
            if (!Character.isLetter(var6) && !Character.isDigit(var6)) {
               this.warning("UFN", "Field name \"" + var1 + "\" contains unconventional character \"" + var6 + "\" (see JLS7 6.8.4)", var2);
               return;
            }
         }
      } else {
         this.warning("UFN1", "\"" + var1 + "\" is neither a conventional field name (JLS7 6.8.4) nor a conventional constant name (JLS7 6.8.5)", var2);
      }
   }

   private void verifyIdentifierIsConventionalLocalVariableOrParameterName(String var1, Location var2) throws CompileException {
      if (!Character.isLowerCase(var1.charAt(0))) {
         this.warning("ULVN1", "Local variable name \"" + var1 + "\" does not begin with a lower-case letter (see JLS7 6.8.6)", var2);
      } else {
         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = var1.charAt(var3);
            if (!Character.isLetter(var4) && !Character.isDigit(var4)) {
               this.warning("ULVN", "Local variable name \"" + var1 + "\" contains unconventional character \"" + var4 + "\" (see JLS7 6.8.6)", var2);
               return;
            }
         }
      }
   }

   public void setSourceVersion(int var1) {
      this.sourceVersion = var1;
   }

   public void setWarningHandler(@Nullable WarningHandler var1) {
      this.warningHandler = var1;
      this.tokenStream.setWarningHandler(var1);
   }

   private void warning(String var1, String var2) throws CompileException {
      this.warning(var1, var2, this.location());
   }

   private void warning(String var1, String var2, @Nullable Location var3) throws CompileException {
      if (this.warningHandler != null) {
         this.warningHandler.handleWarning(var1, var2, var3);
      }
   }

   protected final CompileException compileException(String var1) {
      return compileException(var1, this.location());
   }

   protected static CompileException compileException(String var0, Location var1) {
      return new CompileException(var0, var1);
   }

   private static String join(@Nullable String[] var0, String var1) {
      if (var0 == null) {
         return "(null)";
      }

      if (var0.length == 0) {
         return "(zero length array)";
      }

      StringBuilder var2 = new StringBuilder(var0[0]);

      for (int var3 = 1; var3 < var0.length; var3++) {
         var2.append(var1).append(var0[var3]);
      }

      return var2.toString();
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

   private static boolean hasAccessModifierOtherThan(Java.Modifier[] var0, String... var1) {
      label27:
      for (Java.Modifier var5 : var0) {
         if (var5 instanceof Java.AccessModifier) {
            for (String var9 : var1) {
               if (var9.equals(((Java.AccessModifier)var5).keyword)) {
                  continue label27;
               }
            }

            return true;
         }
      }

      return false;
   }

   private Java.Modifier[] packageModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1);
   }

   private Java.Modifier[] classModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "protected", "private", "abstract", "static", "final", "strictfp");
   }

   private Java.Modifier[] packageMemberClassModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "abstract", "final", "strictfp");
   }

   private Java.Modifier[] fieldModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "protected", "private", "static", "final", "transient", "volatile");
   }

   private Java.Modifier[] methodModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "protected", "private", "abstract", "static", "final", "synchronized", "native", "strictfp");
   }

   private Java.Modifier[] variableModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "final");
   }

   private Java.Modifier[] constructorModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "protected", "private");
   }

   private Java.Modifier[] enumConstantModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "xxx");
   }

   private Java.Modifier[] interfaceModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "protected", "private", "abstract", "static", "strictfp");
   }

   private Java.Modifier[] packageMemberInterfaceModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "abstract", "strictfp");
   }

   private Java.Modifier[] constantModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "static", "final");
   }

   private Java.Modifier[] interfaceMethodModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "private", "abstract", "default", "static", "strictfp");
   }

   private Java.Modifier[] annotationTypeElementModifiers(Java.Modifier[] var1) throws CompileException {
      return this.checkModifiers(var1, "public", "abstract");
   }

   private Java.Modifier[] checkModifiers(Java.Modifier[] var1, String... var2) throws CompileException {
      HashSet var3 = new HashSet();

      for (Java.Modifier var7 : var1) {
         if (var7 instanceof Java.AccessModifier) {
            Java.AccessModifier var8 = (Java.AccessModifier)var7;
            if (!var3.add(var8.keyword)) {
               throw compileException("Duplication access modifier \"" + var8.keyword + "\"", var8.getLocation());
            }

            for (Set var10 : MUTUALLY_EXCLUSIVE_ACCESS_MODIFIERS) {
               HashSet var11 = new HashSet(var3);
               var11.retainAll(var10);
               if (var11.size() > 1) {
                  String[] var12 = var11.toArray(new String[var11.size()]);
                  Arrays.sort(var12);
                  throw compileException("Only one of " + join(var12, " ") + " is allowed", var8.getLocation());
               }
            }
         }
      }

      for (String var17 : var2) {
         var3.remove(var17);
      }

      if (!var3.isEmpty()) {
         String[] var14 = var3.toArray(new String[var3.size()]);
         Arrays.sort(var14);
         throw this.compileException("Access modifier(s) " + join(var14, " ") + " not allowed in this context");
      } else {
         return var1;
      }
   }

   public enum ClassDeclarationContext {
      BLOCK,
      TYPE_DECLARATION,
      COMPILATION_UNIT;
   }

   public enum InterfaceDeclarationContext {
      NAMED_TYPE_DECLARATION,
      COMPILATION_UNIT;
   }

   public enum MethodDeclarationContext {
      CLASS_DECLARATION,
      INTERFACE_DECLARATION,
      ANNOTATION_TYPE_DECLARATION;
   }
}
