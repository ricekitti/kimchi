package org.codehaus.janino.util.signature;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.charstream.StringCharStream;
import org.codehaus.janino.util.charstream.UnexpectedCharacterException;

public class SignatureParser {
   public static final SignatureParser.Options DEFAULT_OPTIONS = new SignatureParser.Options() {
      @Override
      public String beautifyPackageNamePrefix(String var1) {
         return var1;
      }
   };
   private SignatureParser.Options options = DEFAULT_OPTIONS;
   public final SignatureParser.ClassTypeSignature object = new SignatureParser.ClassTypeSignature(
      "java/lang/", "Object", Collections.emptyList(), Collections.emptyList(), this.options
   );
   public static final SignatureParser.PrimitiveTypeSignature BYTE = new SignatureParser.PrimitiveTypeSignature("byte");
   public static final SignatureParser.PrimitiveTypeSignature CHAR = new SignatureParser.PrimitiveTypeSignature("char");
   public static final SignatureParser.PrimitiveTypeSignature DOUBLE = new SignatureParser.PrimitiveTypeSignature("double");
   public static final SignatureParser.PrimitiveTypeSignature FLOAT = new SignatureParser.PrimitiveTypeSignature("float");
   public static final SignatureParser.PrimitiveTypeSignature INT = new SignatureParser.PrimitiveTypeSignature("int");
   public static final SignatureParser.PrimitiveTypeSignature LONG = new SignatureParser.PrimitiveTypeSignature("long");
   public static final SignatureParser.PrimitiveTypeSignature SHORT = new SignatureParser.PrimitiveTypeSignature("short");
   public static final SignatureParser.PrimitiveTypeSignature BOOLEAN = new SignatureParser.PrimitiveTypeSignature("boolean");
   public static final SignatureParser.TypeSignature VOID = new SignatureParser.TypeSignature() {
      @Override
      public String toString() {
         return "void";
      }
   };
   private static final SignatureParser.PrimitiveTypeSignature[] PRIMITIVE_TYPES = new SignatureParser.PrimitiveTypeSignature[]{
      BYTE, CHAR, DOUBLE, FLOAT, INT, LONG, SHORT, BOOLEAN
   };

   public SignatureParser() {
   }

   public SignatureParser(SignatureParser.Options var1) {
      this.options = var1;
   }

   public SignatureParser.ClassSignature decodeClassSignature(String var1) throws SignatureParser.SignatureException {
      try {
         StringCharStream var2 = new StringCharStream(var1);
         SignatureParser.ClassSignature var3 = this.parseClassSignature(var2);
         var2.eoi();
         return var3;
      } catch (SignatureParser.SignatureException var4) {
         throw new SignatureParser.SignatureException("Class signature '" + var1 + "': " + var4.getMessage(), var4);
      } catch (EOFException var5) {
         throw new SignatureParser.SignatureException("Class signature '" + var1 + "': " + var5.getMessage(), var5);
      } catch (UnexpectedCharacterException var6) {
         throw new SignatureParser.SignatureException("Class signature '" + var1 + "': " + var6.getMessage(), var6);
      }
   }

   public SignatureParser.MethodTypeSignature decodeMethodTypeSignature(String var1) throws SignatureParser.SignatureException {
      try {
         StringCharStream var2 = new StringCharStream(var1);
         SignatureParser.MethodTypeSignature var3 = this.parseMethodTypeSignature(var2);
         var2.eoi();
         return var3;
      } catch (SignatureParser.SignatureException var4) {
         throw new SignatureParser.SignatureException("Method type signature '" + var1 + "': " + var4.getMessage(), var4);
      } catch (EOFException var5) {
         throw new SignatureParser.SignatureException("Method type signature '" + var1 + "': " + var5.getMessage(), var5);
      } catch (UnexpectedCharacterException var6) {
         throw new SignatureParser.SignatureException("Method type signature '" + var1 + "': " + var6.getMessage(), var6);
      }
   }

   public SignatureParser.TypeSignature decodeTypeSignature(String var1) throws SignatureParser.SignatureException {
      try {
         StringCharStream var2 = new StringCharStream(var1);
         SignatureParser.TypeSignature var3 = this.parseTypeSignature(var2);
         var2.eoi();
         return var3;
      } catch (SignatureParser.SignatureException var4) {
         throw new SignatureParser.SignatureException("Field type signature '" + var1 + "': " + var4.getMessage(), var4);
      } catch (EOFException var5) {
         throw new SignatureParser.SignatureException("Field type signature '" + var1 + "': " + var5.getMessage(), var5);
      } catch (UnexpectedCharacterException var6) {
         throw new SignatureParser.SignatureException("Field type signature '" + var1 + "': " + var6.getMessage(), var6);
      }
   }

   public SignatureParser.FieldTypeSignature decodeFieldTypeSignature(String var1) throws SignatureParser.SignatureException {
      try {
         StringCharStream var2 = new StringCharStream(var1);
         SignatureParser.FieldTypeSignature var3 = this.parseFieldTypeSignature(var2);
         var2.eoi();
         return var3;
      } catch (SignatureParser.SignatureException var4) {
         throw new SignatureParser.SignatureException("Field type signature '" + var1 + "': " + var4.getMessage(), var4);
      } catch (EOFException var5) {
         throw new SignatureParser.SignatureException("Field type signature '" + var1 + "': " + var5.getMessage(), var5);
      } catch (UnexpectedCharacterException var6) {
         throw new SignatureParser.SignatureException("Field type signature '" + var1 + "': " + var6.getMessage(), var6);
      }
   }

   public SignatureParser.MethodTypeSignature decodeMethodDescriptor(String var1) throws SignatureParser.SignatureException {
      try {
         StringCharStream var2 = new StringCharStream(var1);
         SignatureParser.MethodTypeSignature var3 = this.parseMethodDescriptor(var2);
         var2.eoi();
         return var3;
      } catch (SignatureParser.SignatureException var4) {
         throw new SignatureParser.SignatureException("Method descriptor '" + var1 + "': " + var4.getMessage(), var4);
      } catch (EOFException var5) {
         throw new SignatureParser.SignatureException("Method descriptor '" + var1 + "': " + var5.getMessage(), var5);
      } catch (UnexpectedCharacterException var6) {
         throw new SignatureParser.SignatureException("Method descriptor '" + var1 + "': " + var6.getMessage(), var6);
      }
   }

   private SignatureParser.TypeSignature decodeClassName(String var1) {
      String var2 = var1.replace('/', '.');
      int var3 = var2.lastIndexOf(46) + 1;
      final String var4 = var2.substring(0, var3);
      final String var5 = var2.substring(var3);
      return new SignatureParser.TypeSignature() {
         @Override
         public String toString() {
            return SignatureParser.this.options.beautifyPackageNamePrefix(var4) + var5;
         }
      };
   }

   public SignatureParser.TypeSignature decodeFieldDescriptor(String var1) throws SignatureParser.SignatureException {
      try {
         StringCharStream var2 = new StringCharStream(var1);
         SignatureParser.TypeSignature var3 = this.parseFieldDescriptor(var2);
         var2.eoi();
         return var3;
      } catch (SignatureParser.SignatureException var4) {
         throw new SignatureParser.SignatureException("Field descriptor '" + var1 + "': " + var4.getMessage(), var4);
      } catch (EOFException var5) {
         throw new SignatureParser.SignatureException("Field descriptor '" + var1 + "': " + var5.getMessage(), var5);
      } catch (UnexpectedCharacterException var6) {
         throw new SignatureParser.SignatureException("Field descriptor '" + var1 + "': " + var6.getMessage(), var6);
      }
   }

   public SignatureParser.TypeSignature decodeClassNameOrFieldDescriptor(String var1) throws SignatureParser.SignatureException {
      return Character.isJavaIdentifierStart(var1.charAt(0)) ? this.decodeClassName(var1) : this.decodeFieldDescriptor(var1);
   }

   public SignatureParser.TypeSignature decodeReturnType(String var1) throws SignatureParser.SignatureException {
      try {
         StringCharStream var2 = new StringCharStream(var1);
         SignatureParser.TypeSignature var3 = this.parseReturnType(var2);
         var2.eoi();
         return var3;
      } catch (SignatureParser.SignatureException var4) {
         throw new SignatureParser.SignatureException("Return type '" + var1 + "': " + var4.getMessage(), var4);
      } catch (EOFException var5) {
         throw new SignatureParser.SignatureException("Return type '" + var1 + "': " + var5.getMessage(), var5);
      } catch (UnexpectedCharacterException var6) {
         throw new SignatureParser.SignatureException("Return type '" + var1 + "': " + var6.getMessage(), var6);
      }
   }

   private SignatureParser.TypeSignature parseFieldDescriptor(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      return this.parseTypeSignature(var1);
   }

   private SignatureParser.MethodTypeSignature parseMethodDescriptor(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      return this.parseMethodTypeSignature(var1);
   }

   private SignatureParser.ClassSignature parseClassSignature(StringCharStream var1) throws EOFException, SignatureParser.SignatureException, UnexpectedCharacterException {
      ArrayList var2 = new ArrayList();
      if (var1.peekRead('<')) {
         while (!var1.peekRead('>')) {
            var2.add(this.parseFormalTypeParameter(var1));
         }
      }

      SignatureParser.ClassTypeSignature var3 = this.parseClassTypeSignature(var1);
      ArrayList var4 = new ArrayList();

      while (!var1.atEoi()) {
         var4.add(this.parseClassTypeSignature(var1));
      }

      return new SignatureParser.ClassSignature(var2, var3, var4);
   }

   private SignatureParser.MethodTypeSignature parseMethodTypeSignature(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      ArrayList var2 = new ArrayList();
      if (var1.peekRead('<')) {
         while (!var1.peekRead('>')) {
            var2.add(this.parseFormalTypeParameter(var1));
         }
      }

      var1.read('(');
      ArrayList var3 = new ArrayList();

      while (!var1.peekRead(')')) {
         var3.add(this.parseTypeSignature(var1));
      }

      SignatureParser.TypeSignature var4 = this.parseReturnType(var1);
      ArrayList var5 = new ArrayList();

      while (!var1.atEoi()) {
         var5.add(this.parseThrowsSignature(var1));
      }

      return new SignatureParser.MethodTypeSignature(var2, var3, var4, var5);
   }

   private SignatureParser.TypeSignature parseReturnType(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      return var1.peekRead('V') ? VOID : this.parseTypeSignature(var1);
   }

   private SignatureParser.ThrowsSignature parseThrowsSignature(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      var1.read('^');
      return var1.peek('T') ? parseTypeVariableSignature(var1) : this.parseClassTypeSignature(var1);
   }

   private SignatureParser.ClassTypeSignature parseClassTypeSignature(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      var1.read('L');
      String var2 = "";
      ArrayList var4 = new ArrayList();

      String var3;
      label39:
      while (true) {
         String var5 = parseIdentifier(var1);
         switch (var1.peek("<./;")) {
            case 0:
               var1.read('<');
               var3 = var5;

               while (true) {
                  if (var1.peekRead('>')) {
                     break label39;
                  }

                  var4.add(this.parseTypeArgument(var1));
               }
            case 1:
               var3 = var5;
               break label39;
            case 2:
               var2 = var2 + var5 + '/';
               var1.read();
               break;
            case 3:
               var3 = var5;
               break label39;
            default:
               var1.read("<./;");
         }
      }

      ArrayList var8 = new ArrayList();

      while (var1.peekRead('.')) {
         String var6 = parseIdentifierRest(var1);
         ArrayList var7 = new ArrayList();
         if (var1.peekRead('<')) {
            while (!var1.peekRead('>')) {
               var7.add(this.parseTypeArgument(var1));
            }
         }

         var8.add(new SignatureParser.SimpleClassTypeSignature(var6, var7));
      }

      var1.read(';');
      return new SignatureParser.ClassTypeSignature(var2, var3, var4, var8, this.options);
   }

   private static String parseIdentifier(StringCharStream var0) throws EOFException, SignatureParser.SignatureException {
      char var1 = var0.read();
      if (!Character.isJavaIdentifierStart(var1)) {
         throw new SignatureParser.SignatureException("Identifier expected instead of '" + var1 + "'");
      }

      StringBuilder var2 = new StringBuilder().append(var1);

      while (Character.isJavaIdentifierPart(var0.peek())) {
         var2.append(var0.read());
      }

      return var2.toString();
   }

   private static String parseIdentifierRest(StringCharStream var0) throws EOFException, SignatureParser.SignatureException {
      char var1 = var0.read();
      if (!Character.isJavaIdentifierPart(var1)) {
         throw new SignatureParser.SignatureException("Identifier rest expected instead of '" + var1 + "'");
      }

      StringBuilder var2 = new StringBuilder().append(var1);

      while (Character.isJavaIdentifierPart(var0.peek())) {
         var2.append(var0.read());
      }

      return var2.toString();
   }

   private static SignatureParser.TypeVariableSignature parseTypeVariableSignature(StringCharStream var0) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      var0.read('T');
      String var1 = parseIdentifier(var0);
      var0.read(';');
      return new SignatureParser.TypeVariableSignature(var1);
   }

   private SignatureParser.FormalTypeParameter parseFormalTypeParameter(StringCharStream var1) throws EOFException, SignatureParser.SignatureException, UnexpectedCharacterException {
      String var2 = parseIdentifier(var1);
      var1.read(':');
      SignatureParser.FieldTypeSignature var3 = !var1.peek(':') ? this.parseFieldTypeSignature(var1) : null;
      ArrayList var4 = new ArrayList();

      while (var1.peekRead(':')) {
         var4.add(this.parseFieldTypeSignature(var1));
      }

      return new SignatureParser.FormalTypeParameter(var2, var3, var4);
   }

   private SignatureParser.TypeSignature parseTypeSignature(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      int var2 = var1.peekRead("BCDFIJSZ");
      return var2 != -1 ? PRIMITIVE_TYPES[var2] : this.parseFieldTypeSignature(var1);
   }

   private SignatureParser.FieldTypeSignature parseFieldTypeSignature(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      switch (var1.peek("L[T")) {
         case 0:
            return this.parseClassTypeSignature(var1);
         case 1:
            return this.parseArrayTypeSignature(var1);
         case 2:
            return parseTypeVariableSignature(var1);
         default:
            throw new SignatureParser.SignatureException(
               "Parsing field type signature \"" + var1 + "\": Class type signature, array type signature or type variable signature expected"
            );
      }
   }

   private SignatureParser.FieldTypeSignature parseArrayTypeSignature(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      var1.read('[');
      return new SignatureParser.ArrayTypeSignature(this.parseTypeSignature(var1));
   }

   private SignatureParser.TypeArgument parseTypeArgument(StringCharStream var1) throws EOFException, UnexpectedCharacterException, SignatureParser.SignatureException {
      if (var1.peekRead('+')) {
         return new SignatureParser.TypeArgument(SignatureParser.TypeArgument.Mode.EXTENDS, this.parseFieldTypeSignature(var1));
      } else if (var1.peekRead('-')) {
         return new SignatureParser.TypeArgument(SignatureParser.TypeArgument.Mode.SUPER, this.parseFieldTypeSignature(var1));
      } else {
         return var1.peekRead('*')
            ? new SignatureParser.TypeArgument(SignatureParser.TypeArgument.Mode.ANY, null)
            : new SignatureParser.TypeArgument(SignatureParser.TypeArgument.Mode.NONE, this.parseFieldTypeSignature(var1));
      }
   }

   public static class ArrayTypeSignature implements SignatureParser.FieldTypeSignature {
      public final SignatureParser.TypeSignature componentTypeSignature;

      public ArrayTypeSignature(SignatureParser.TypeSignature var1) {
         this.componentTypeSignature = var1;
      }

      @Override
      public <T, EX extends Throwable> T accept(SignatureParser.FieldTypeSignatureVisitor<T, EX> var1) throws EX {
         return (T)var1.visitArrayTypeSignature(this);
      }

      @Override
      public String toString() {
         return this.componentTypeSignature.toString() + "[]";
      }
   }

   public static class ClassSignature {
      public final List<SignatureParser.FormalTypeParameter> formalTypeParameters;
      public SignatureParser.ClassTypeSignature superclassSignature;
      public final List<SignatureParser.ClassTypeSignature> superinterfaceSignatures;

      public ClassSignature(
         List<SignatureParser.FormalTypeParameter> var1, SignatureParser.ClassTypeSignature var2, List<SignatureParser.ClassTypeSignature> var3
      ) {
         this.formalTypeParameters = var1;
         this.superclassSignature = var2;
         this.superinterfaceSignatures = var3;
      }

      public String toString(String var1) {
         StringBuilder var2 = new StringBuilder(var1);
         if (!this.formalTypeParameters.isEmpty()) {
            Iterator var3 = this.formalTypeParameters.iterator();
            var2.append('<').append(((SignatureParser.FormalTypeParameter)var3.next()).toString());

            while (var3.hasNext()) {
               var2.append(", ").append(((SignatureParser.FormalTypeParameter)var3.next()).toString());
            }

            var2.append('>');
         }

         var2.append(" extends ").append(this.superclassSignature.toString());
         if (!this.superinterfaceSignatures.isEmpty()) {
            Iterator var4 = this.superinterfaceSignatures.iterator();
            var2.append(" implements ").append(((SignatureParser.ClassTypeSignature)var4.next()).toString());

            while (var4.hasNext()) {
               var2.append(", ").append(((SignatureParser.ClassTypeSignature)var4.next()).toString());
            }
         }

         return var2.toString();
      }
   }

   public static class ClassTypeSignature implements SignatureParser.ThrowsSignature, SignatureParser.FieldTypeSignature {
      public final String packageSpecifier;
      public final String simpleClassName;
      public final List<SignatureParser.TypeArgument> typeArguments;
      public final List<SignatureParser.SimpleClassTypeSignature> suffixes;
      private final SignatureParser.Options options;

      public ClassTypeSignature(
         String var1, String var2, List<SignatureParser.TypeArgument> var3, List<SignatureParser.SimpleClassTypeSignature> var4, SignatureParser.Options var5
      ) {
         this.packageSpecifier = var1;
         this.simpleClassName = var2;
         this.typeArguments = var3;
         this.suffixes = var4;
         this.options = var5;
      }

      @Override
      public <T, EX extends Throwable> T accept(SignatureParser.FieldTypeSignatureVisitor<T, EX> var1) throws EX {
         return (T)var1.visitClassTypeSignature(this);
      }

      @Override
      public String toString() {
         String var1 = this.packageSpecifier.replace('/', '.');
         StringBuilder var2 = new StringBuilder().append(this.options.beautifyPackageNamePrefix(var1)).append(this.simpleClassName);
         if (!this.typeArguments.isEmpty()) {
            Iterator var3 = this.typeArguments.iterator();
            var2.append('<').append(((SignatureParser.TypeArgument)var3.next()).toString());

            while (var3.hasNext()) {
               var2.append(", ").append(((SignatureParser.TypeArgument)var3.next()).toString());
            }

            var2.append('>');
         }

         for (SignatureParser.SimpleClassTypeSignature var4 : this.suffixes) {
            var2.append('.').append(var4.toString());
         }

         return var2.toString();
      }
   }

   public interface FieldTypeSignature extends SignatureParser.TypeSignature {
      <T, EX extends Throwable> T accept(SignatureParser.FieldTypeSignatureVisitor<T, EX> var1) throws EX;

      @Override
      String toString();
   }

   public interface FieldTypeSignatureVisitor<T, EX extends Throwable> {
      T visitArrayTypeSignature(SignatureParser.ArrayTypeSignature var1) throws EX;

      T visitClassTypeSignature(SignatureParser.ClassTypeSignature var1) throws EX;

      T visitTypeVariableSignature(SignatureParser.TypeVariableSignature var1) throws EX;
   }

   public static class FormalTypeParameter {
      public final String identifier;
      @Nullable
      public final SignatureParser.FieldTypeSignature classBound;
      public final List<SignatureParser.FieldTypeSignature> interfaceBounds;

      public FormalTypeParameter(String var1, @Nullable SignatureParser.FieldTypeSignature var2, List<SignatureParser.FieldTypeSignature> var3) {
         this.identifier = var1;
         this.classBound = var2;
         this.interfaceBounds = var3;
      }

      @Override
      public String toString() {
         SignatureParser.FieldTypeSignature var1 = this.classBound;
         if (var1 == null) {
            Iterator var5 = this.interfaceBounds.iterator();
            if (!var5.hasNext()) {
               return this.identifier;
            }

            StringBuilder var6 = new StringBuilder(this.identifier).append(" extends ").append(((SignatureParser.FieldTypeSignature)var5.next()).toString());

            while (var5.hasNext()) {
               var6.append(" & ").append(((SignatureParser.FieldTypeSignature)var5.next()).toString());
            }

            return var6.toString();
         } else {
            StringBuilder var2 = new StringBuilder(this.identifier).append(" extends ").append(var1.toString());

            for (SignatureParser.FieldTypeSignature var4 : this.interfaceBounds) {
               var2.append(" & ").append(var4.toString());
            }

            return var2.toString();
         }
      }
   }

   public static class MethodTypeSignature {
      public final List<SignatureParser.FormalTypeParameter> formalTypeParameters;
      public final List<SignatureParser.TypeSignature> parameterTypes;
      public final SignatureParser.TypeSignature returnType;
      public final List<SignatureParser.ThrowsSignature> thrownTypes;

      public MethodTypeSignature(
         List<SignatureParser.FormalTypeParameter> var1,
         List<SignatureParser.TypeSignature> var2,
         SignatureParser.TypeSignature var3,
         List<SignatureParser.ThrowsSignature> var4
      ) {
         this.formalTypeParameters = var1;
         this.parameterTypes = var2;
         this.returnType = var3;
         this.thrownTypes = var4;
      }

      public String toString(String var1, String var2) {
         StringBuilder var3 = new StringBuilder();
         if (!this.formalTypeParameters.isEmpty()) {
            Iterator var4 = this.formalTypeParameters.iterator();
            var3.append('<' + ((SignatureParser.FormalTypeParameter)var4.next()).toString());

            while (var4.hasNext()) {
               var3.append(", " + ((SignatureParser.FormalTypeParameter)var4.next()).toString());
            }

            var3.append("> ");
         }

         if ("<init>".equals(var2) && this.returnType == SignatureParser.VOID) {
            var3.append(var1);
         } else {
            var3.append(var1).append('.').append(var2);
         }

         var3.append('(');
         Iterator var6 = this.parameterTypes.iterator();
         if (var6.hasNext()) {
            while (true) {
               var3.append(((SignatureParser.TypeSignature)var6.next()).toString());
               if (!var6.hasNext()) {
                  break;
               }

               var3.append(", ");
            }
         }

         var3.append(')');
         if (!this.thrownTypes.isEmpty()) {
            Iterator var5 = this.thrownTypes.iterator();
            var3.append(" throws ").append(var5.next());

            while (var6.hasNext()) {
               var3.append(", ").append(var5.next());
            }
         }

         if (this.returnType != SignatureParser.VOID) {
            var3.append(" => ").append(this.returnType.toString());
         }

         return var3.toString();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (!this.formalTypeParameters.isEmpty()) {
            Iterator var2 = this.formalTypeParameters.iterator();
            var1.append('<' + ((SignatureParser.FormalTypeParameter)var2.next()).toString());

            while (var2.hasNext()) {
               var1.append(", " + ((SignatureParser.FormalTypeParameter)var2.next()).toString());
            }

            var1.append("> ");
         }

         var1.append('(');
         Iterator var3 = this.parameterTypes.iterator();
         if (var3.hasNext()) {
            var1.append(var3.next());

            while (var3.hasNext()) {
               var1.append(", ").append(var3.next());
            }
         }

         var1.append(')');
         if (this.returnType != SignatureParser.VOID) {
            var1.append(" => ").append(this.returnType.toString());
         }

         return var1.toString();
      }
   }

   public interface Options {
      String beautifyPackageNamePrefix(String var1);
   }

   public static class PrimitiveTypeSignature implements SignatureParser.TypeSignature {
      public final String typeName;

      PrimitiveTypeSignature(String var1) {
         this.typeName = var1;
      }

      @Override
      public String toString() {
         return this.typeName;
      }
   }

   public static class SignatureException extends Exception {
      private static final long serialVersionUID = 1L;

      public SignatureException(String var1) {
         super(var1);
      }

      public SignatureException(String var1, Throwable var2) {
         super(var1, var2);
      }
   }

   public static class SimpleClassTypeSignature {
      public final String simpleClassName;
      public final List<SignatureParser.TypeArgument> typeArguments;

      public SimpleClassTypeSignature(String var1, List<SignatureParser.TypeArgument> var2) {
         this.simpleClassName = var1;
         this.typeArguments = var2;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.simpleClassName);
         if (!this.typeArguments.isEmpty()) {
            Iterator var2 = this.typeArguments.iterator();
            var1.append('<').append(((SignatureParser.TypeArgument)var2.next()).toString());

            while (var2.hasNext()) {
               var1.append(", ").append(((SignatureParser.TypeArgument)var2.next()).toString());
            }

            var1.append('>');
         }

         return var1.toString();
      }
   }

   public interface ThrowsSignature {
   }

   public static class TypeArgument {
      public final SignatureParser.TypeArgument.Mode mode;
      @Nullable
      public final SignatureParser.FieldTypeSignature fieldTypeSignature;

      public TypeArgument(SignatureParser.TypeArgument.Mode var1, @Nullable SignatureParser.FieldTypeSignature var2) {
         assert var1 == SignatureParser.TypeArgument.Mode.ANY ^ var2 != null;
         this.mode = var1;
         this.fieldTypeSignature = var2;
      }

      @Override
      public String toString() {
         SignatureParser.FieldTypeSignature var1 = this.fieldTypeSignature;
         switch (this.mode) {
            case EXTENDS:
               assert var1 != null;
               return "extends " + var1.toString();
            case SUPER:
               assert var1 != null;
               return "super " + var1.toString();
            case ANY:
               return "*";
            case NONE:
               assert var1 != null;
               return var1.toString();
            default:
               throw new IllegalStateException();
         }
      }

      enum Mode {
         EXTENDS,
         SUPER,
         ANY,
         NONE;
      }
   }

   public interface TypeSignature {
      @Override
      String toString();
   }

   public static class TypeVariableSignature implements SignatureParser.ThrowsSignature, SignatureParser.FieldTypeSignature {
      public String identifier;

      public TypeVariableSignature(String var1) {
         this.identifier = var1;
      }

      @Override
      public <T, EX extends Throwable> T accept(SignatureParser.FieldTypeSignatureVisitor<T, EX> var1) throws EX {
         return (T)var1.visitTypeVariableSignature(this);
      }

      @Override
      public String toString() {
         return this.identifier;
      }
   }
}
