package org.codehaus.janino;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Logger;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.util.ClassFile;
import org.codehaus.janino.util.signature.SignatureParser;

public class ClassFileIClass extends IClass {
   private static final Logger LOGGER = Logger.getLogger(ClassFileIClass.class.getName());
   private final ClassFile classFile;
   private final IClassLoader iClassLoader;
   private final short accessFlags;
   @Nullable
   private final SignatureParser.ClassSignature classSignature;
   private final Map<ClassFile.FieldInfo, IClass.IField> resolvedFields = new HashMap<>();
   private final Map<String, IClass> resolvedClasses = new HashMap<>();
   private final Map<ClassFile.MethodInfo, IClass.IInvocable> resolvedMethods = new HashMap<>();

   public ClassFileIClass(ClassFile var1, IClassLoader var2) {
      this.classFile = var1;
      this.iClassLoader = var2;
      this.accessFlags = var1.accessFlags;
      ClassFile.SignatureAttribute var3 = var1.getSignatureAttribute();
      if (var3 == null) {
         this.classSignature = null;
      } else {
         try {
            this.classSignature = new SignatureParser().decodeClassSignature(var3.getSignature(var1));
         } catch (SignatureParser.SignatureException var5) {
            throw new InternalCompilerException("Decoding signature of \"" + this + "\"", var5);
         }
      }
   }

   @Override
   protected ITypeVariable[] getITypeVariables2() throws CompileException {
      SignatureParser.ClassSignature var1 = this.classSignature;
      if (var1 == null) {
         return new ITypeVariable[0];
      }

      ITypeVariable[] var2 = new ITypeVariable[var1.formalTypeParameters.size()];

      for (int var3 = 0; var3 < var2.length; var3++) {
         final SignatureParser.FormalTypeParameter var4 = var1.formalTypeParameters.get(var3);
         final ITypeVariableOrIClass[] var5 = this.getBounds(var4);
         var2[var3] = new ITypeVariable() {
            @Override
            public String getName() {
               return var4.identifier;
            }

            @Override
            public ITypeVariableOrIClass[] getBounds() {
               return var5;
            }

            @Override
            public String toString() {
               ITypeVariableOrIClass[] var1x = this.getBounds();
               String var2x = this.getName() + " extends " + var1x[0];

               for (int var3x = 1; var3x < var1x.length; var3x++) {
                  var2x = var2x + " & " + var1x[var3x];
               }

               return var2x;
            }
         };
      }

      return var2;
   }

   private ITypeVariableOrIClass[] getBounds(SignatureParser.FormalTypeParameter var1) throws CompileException {
      ArrayList var2 = new ArrayList();
      if (var1.classBound != null) {
         var2.add(this.fieldTypeSignatureToITypeVariableOrIClass(var1.classBound));
      }

      return var2.toArray(new ITypeVariableOrIClass[var2.size()]);
   }

   private ITypeVariableOrIClass fieldTypeSignatureToITypeVariableOrIClass(SignatureParser.FieldTypeSignature var1) throws CompileException {
      return var1.accept(new SignatureParser.FieldTypeSignatureVisitor<ITypeVariableOrIClass, CompileException>() {
         public ITypeVariableOrIClass visitArrayTypeSignature(SignatureParser.ArrayTypeSignature var1) {
            throw new AssertionError(var1);
         }

         public ITypeVariableOrIClass visitClassTypeSignature(SignatureParser.ClassTypeSignature var1) throws CompileException {
            String var2 = Descriptor.fromClassName(var1.packageSpecifier + var1.simpleClassName);

            IClass var3;
            try {
               var3 = ClassFileIClass.this.iClassLoader.loadIClass(var2);
            } catch (ClassNotFoundException var5) {
               throw new CompileException("Loading \"" + Descriptor.toClassName(var2) + "\"", null, var5);
            }

            if (var3 == null) {
               throw new CompileException("Cannot load \"" + Descriptor.toClassName(var2) + "\"", null);
            } else {
               return var3;
            }
         }

         public ITypeVariableOrIClass visitTypeVariableSignature(final SignatureParser.TypeVariableSignature var1) {
            return new ITypeVariable() {
               @Override
               public String getName() {
                  return var1.identifier;
               }

               @Override
               public ITypeVariableOrIClass[] getBounds() {
                  throw new AssertionError(this);
               }
            };
         }
      });
   }

   @Override
   protected IClass.IConstructor[] getDeclaredIConstructors2() {
      ArrayList var1 = new ArrayList();

      for (ClassFile.MethodInfo var3 : this.classFile.methodInfos) {
         IClass.IInvocable var4;
         try {
            var4 = this.resolveMethod(var3);
         } catch (ClassNotFoundException var6) {
            throw new InternalCompilerException(var6.getMessage(), var6);
         }

         if (var4 instanceof IClass.IConstructor) {
            var1.add(var4);
         }
      }

      return var1.toArray(new IClass.IConstructor[var1.size()]);
   }

   @Override
   protected IClass.IMethod[] getDeclaredIMethods2() {
      ArrayList var1 = new ArrayList();

      for (ClassFile.MethodInfo var3 : this.classFile.methodInfos) {
         IClass.IInvocable var4;
         try {
            var4 = this.resolveMethod(var3);
         } catch (ClassNotFoundException var6) {
            throw new InternalCompilerException(var6.getMessage(), var6);
         }

         if (var4 instanceof IClass.IMethod) {
            var1.add((IClass.IMethod)var4);
         }
      }

      return var1.toArray(new IClass.IMethod[var1.size()]);
   }

   @Override
   protected IClass.IField[] getDeclaredIFields2() {
      IClass.IField[] var1 = new IClass.IField[this.classFile.fieldInfos.size()];

      for (int var2 = 0; var2 < this.classFile.fieldInfos.size(); var2++) {
         try {
            var1[var2] = this.resolveField(this.classFile.fieldInfos.get(var2));
         } catch (ClassNotFoundException var4) {
            throw new InternalCompilerException(var4.getMessage(), var4);
         }
      }

      return var1;
   }

   @Override
   protected IClass[] getDeclaredIClasses2() throws CompileException {
      ClassFile.InnerClassesAttribute var1 = this.classFile.getInnerClassesAttribute();
      if (var1 == null) {
         return new IClass[0];
      }

      ArrayList var2 = new ArrayList();

      for (ClassFile.InnerClassesAttribute.Entry var4 : var1.getEntries()) {
         if (var4.outerClassInfoIndex == this.classFile.thisClass) {
            try {
               var2.add(this.resolveClass(var4.innerClassInfoIndex));
            } catch (ClassNotFoundException var6) {
               throw new CompileException(var6.getMessage(), null);
            }
         }
      }

      return var2.toArray(new IClass[var2.size()]);
   }

   @Nullable
   @Override
   protected IClass getDeclaringIClass2() throws CompileException {
      ClassFile.InnerClassesAttribute var1 = this.classFile.getInnerClassesAttribute();
      if (var1 == null) {
         return null;
      }

      for (ClassFile.InnerClassesAttribute.Entry var3 : var1.getEntries()) {
         if (var3.innerClassInfoIndex == this.classFile.thisClass) {
            if (var3.outerClassInfoIndex == 0) {
               return null;
            }

            try {
               return this.resolveClass(var3.outerClassInfoIndex);
            } catch (ClassNotFoundException var5) {
               throw new CompileException(var5.getMessage(), null);
            }
         }
      }

      return null;
   }

   @Nullable
   @Override
   protected IClass getOuterIClass2() throws CompileException {
      ClassFile.InnerClassesAttribute var1 = this.classFile.getInnerClassesAttribute();
      if (var1 == null) {
         return null;
      }

      for (ClassFile.InnerClassesAttribute.Entry var3 : var1.getEntries()) {
         if (var3.innerClassInfoIndex == this.classFile.thisClass) {
            if (var3.outerClassInfoIndex == 0) {
               return null;
            }

            if (Mod.isStatic(var3.innerClassAccessFlags)) {
               return null;
            }

            try {
               return this.resolveClass(var3.outerClassInfoIndex);
            } catch (ClassNotFoundException var5) {
               throw new CompileException(var5.getMessage(), null);
            }
         }
      }

      return null;
   }

   @Nullable
   @Override
   protected IClass getSuperclass2() throws CompileException {
      if (this.classFile.superclass != 0 && (this.classFile.accessFlags & 512) == 0) {
         try {
            return this.resolveClass(this.classFile.superclass);
         } catch (ClassNotFoundException var2) {
            throw new CompileException(var2.getMessage(), null);
         }
      } else {
         return null;
      }
   }

   @Override
   public Access getAccess() {
      return accessFlags2Access(this.accessFlags);
   }

   @Override
   public boolean isFinal() {
      return Mod.isFinal(this.accessFlags);
   }

   @Override
   protected IClass[] getInterfaces2() throws CompileException {
      return this.resolveClasses(this.classFile.interfaces);
   }

   @Override
   public boolean isAbstract() {
      return Mod.isAbstract(this.accessFlags);
   }

   @Override
   protected String getDescriptor2() {
      return Descriptor.fromClassName(this.classFile.getThisClassName());
   }

   @Override
   public boolean isEnum() {
      return Mod.isEnum(this.accessFlags);
   }

   @Override
   public boolean isInterface() {
      return Mod.isInterface(this.accessFlags);
   }

   @Override
   public boolean isArray() {
      return false;
   }

   @Override
   public boolean isPrimitive() {
      return false;
   }

   @Override
   public boolean isPrimitiveNumeric() {
      return false;
   }

   @Nullable
   @Override
   protected IClass getComponentType2() {
      return null;
   }

   @Override
   protected IClass.IAnnotation[] getIAnnotations2() throws CompileException {
      return this.toIAnnotations(this.classFile.getAnnotations(true));
   }

   private IClass.IAnnotation[] toIAnnotations(ClassFile.Annotation[] var1) throws CompileException {
      int var2 = var1.length;
      if (var2 == 0) {
         return new IClass.IAnnotation[0];
      }

      IClass.IAnnotation[] var3 = new IClass.IAnnotation[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.toIAnnotation(var1[var4]);
      }

      return var3;
   }

   private IClass.IAnnotation toIAnnotation(final ClassFile.Annotation var1) throws CompileException {
      final HashMap var2 = new HashMap();

      for (Entry var4 : var1.elementValuePairs.entrySet()) {
         Short var5 = (Short)var4.getKey();
         ClassFile.ElementValue var6 = (ClassFile.ElementValue)var4.getValue();
         Object var7 = var6.accept(new ClassFile.ElementValue.Visitor<Object, CompileException>() {
            final ClassFile cf = ClassFileIClass.this.classFile;

            @Override
            public Object visitBooleanElementValue(ClassFile.BooleanElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitByteElementValue(ClassFile.ByteElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitCharElementValue(ClassFile.CharElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitClassElementValue(ClassFile.ClassElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitDoubleElementValue(ClassFile.DoubleElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitFloatElementValue(ClassFile.FloatElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitIntElementValue(ClassFile.IntElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitLongElementValue(ClassFile.LongElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitShortElementValue(ClassFile.ShortElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitStringElementValue(ClassFile.StringElementValue var1) {
               return this.getConstantValue(var1.constantValueIndex);
            }

            @Override
            public Object visitAnnotation(ClassFile.Annotation var1) {
               throw new AssertionError("NYI");
            }

            @Override
            public Object visitArrayElementValue(ClassFile.ArrayElementValue var1) throws CompileException {
               Object[] var2x = new Object[var1.values.length];

               for (int var3 = 0; var3 < var2x.length; var3++) {
                  var2x[var3] = var1.values[var3].accept(this);
               }

               return var2x;
            }

            @Override
            public Object visitEnumConstValue(ClassFile.EnumConstValue var1) throws CompileException {
               IClass var2x;
               try {
                  var2x = ClassFileIClass.this.resolveClass(this.cf.getConstantUtf8(var1.typeNameIndex));
               } catch (ClassNotFoundException var5x) {
                  throw new CompileException("Resolving enum element value: " + var5x.getMessage(), null);
               }

               String var3 = this.cf.getConstantUtf8(var1.constNameIndex);
               IClass.IField var4x = var2x.getDeclaredIField(var3);
               if (var4x == null) {
                  throw new CompileException("Enum \"" + var2x + "\" has no constant \"" + var3 + "", null);
               } else {
                  return var4x;
               }
            }

            private Object getConstantValue(short var1) {
               return this.cf.getConstantValuePoolInfo(var1).getValue(this.cf);
            }
         });
         var2.put(this.classFile.getConstantUtf8(var5), var7);
      }

      return new IClass.IAnnotation() {
         @Override
         public Object getElementValue(String var1x) {
            return var2.get(var1x);
         }

         public IClass getAnnotationType() throws CompileException {
            try {
               return ClassFileIClass.this.resolveClass(ClassFileIClass.this.classFile.getConstantUtf8(var1.typeIndex));
            } catch (ClassNotFoundException var2x) {
               throw new CompileException("Resolving annotation type: " + var2x.getMessage(), null);
            }
         }

         @Override
         public String toString() {
            String var1x = "@" + Descriptor.toClassName(ClassFileIClass.this.classFile.getConstantUtf8(var1.typeIndex));
            StringBuilder var2x = null;

            for (Entry var4 : var2.entrySet()) {
               if (var2x == null) {
                  var2x = new StringBuilder("(");
               } else {
                  var2x.append(", ");
               }

               var2x.append((String)var4.getKey()).append(" = ").append(var4.getValue());
            }

            return var2x == null ? var1x : var1x + var2x.toString() + ")";
         }
      };
   }

   public void resolveAllClasses() throws ClassNotFoundException {
      for (short var1 = 1; var1 < this.classFile.getConstantPoolSize(); var1++) {
         ClassFile.ConstantPoolInfo var2 = this.classFile.getConstantPoolInfo(var1);
         if (var2 instanceof ClassFile.ConstantClassInfo) {
            this.resolveClass(var1);
         } else if (var2 instanceof ClassFile.ConstantNameAndTypeInfo) {
            String var3 = ((ClassFile.ConstantNameAndTypeInfo)var2).getDescriptor(this.classFile);
            if (var3.charAt(0) == '(') {
               MethodDescriptor var4 = new MethodDescriptor(var3);
               this.resolveClass(var4.returnFd);

               for (String var8 : var4.parameterFds) {
                  this.resolveClass(var8);
               }
            } else {
               this.resolveClass(var3);
            }
         }

         if (var2.isWide()) {
            var1++;
         }
      }
   }

   private IClass resolveClass(short var1) throws ClassNotFoundException {
      LOGGER.entering(null, "resolveClass", var1);
      String var2 = this.classFile.getConstantClassInfo(var1).getName(this.classFile);

      try {
         return this.resolveClass(Descriptor.fromInternalForm(var2));
      } catch (RuntimeException var4) {
         throw new RuntimeException("Resolving class \"" + var2 + "\": " + var4.getMessage(), var4);
      }
   }

   private IClass resolveClass(String var1) throws ClassNotFoundException {
      LOGGER.entering(null, "resolveIClass", var1);
      IClass var2 = this.resolvedClasses.get(var1);
      if (var2 != null) {
         return var2;
      }

      var2 = this.iClassLoader.loadIClass(var1);
      if (var2 == null) {
         throw new ClassNotFoundException(var1);
      }

      this.resolvedClasses.put(var1, var2);
      return var2;
   }

   private IClass[] resolveClasses(short[] var1) throws CompileException {
      IClass[] var2 = new IClass[var1.length];

      for (int var3 = 0; var3 < var2.length; var3++) {
         try {
            var2[var3] = this.resolveClass(var1[var3]);
         } catch (ClassNotFoundException var5) {
            throw new CompileException(var5.getMessage(), null);
         }
      }

      return var2;
   }

   private IClass.IInvocable resolveMethod(final ClassFile.MethodInfo var1) throws ClassNotFoundException {
      IClass.IInvocable var2 = this.resolvedMethods.get(var1);
      if (var2 != null) {
         return var2;
      }

      final String var3 = var1.getName();
      MethodDescriptor var4 = new MethodDescriptor(var1.getDescriptor());
      final IClass var5 = this.resolveClass(var4.returnFd);
      final IClass[] var6 = new IClass[var4.parameterFds.length];

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] = this.resolveClass(var4.parameterFds[var7]);
      }

      IClass[] var17 = null;
      ClassFile.AttributeInfo[] var8 = var1.getAttributes();

      for (ClassFile.AttributeInfo var12 : var8) {
         if (var12 instanceof ClassFile.ExceptionsAttribute) {
            ClassFile.ConstantClassInfo[] var13 = ((ClassFile.ExceptionsAttribute)var12).getExceptions(this.classFile);
            var17 = new IClass[var13.length];

            for (int var14 = 0; var14 < var17.length; var14++) {
               var17[var14] = this.resolveClass(Descriptor.fromInternalForm(var13[var14].getName(this.classFile)));
            }
         }
      }

      final IClass[] var18 = var17 == null ? new IClass[0] : var17;
      final Access var19 = accessFlags2Access(var1.getAccessFlags());

      final IClass.IAnnotation[] var20;
      try {
         var20 = this.toIAnnotations(var1.getAnnotations(true));
      } catch (CompileException var15) {
         throw new InternalCompilerException(var15.getMessage(), var15);
      }

      if ("<init>".equals(var3)) {
         var2 = new IClass.IConstructor() {
            @Override
            public boolean isVarargs() {
               return Mod.isVarargs(var1.getAccessFlags());
            }

            @Override
            public IClass[] getParameterTypes2() throws CompileException {
               IClass var1x = ClassFileIClass.this.getOuterIClass();
               if (var1x != null) {
                  if (var6.length < 1) {
                     throw new InternalCompilerException("Inner class constructor lacks magic first parameter");
                  }

                  if (var6[0] != var1x) {
                     throw new InternalCompilerException(
                        "Magic first parameter of inner class constructor has type \""
                           + var6[0].toString()
                           + "\" instead of that of its enclosing instance (\""
                           + var1x.toString()
                           + "\")"
                     );
                  }

                  IClass[] var2x = new IClass[var6.length - 1];
                  System.arraycopy(var6, 1, var2x, 0, var2x.length);
                  return var2x;
               } else {
                  return var6;
               }
            }

            @Override
            public IClass[] getThrownExceptions2() {
               return var18;
            }

            @Override
            public Access getAccess() {
               return var19;
            }

            @Override
            public IClass.IAnnotation[] getAnnotations() {
               return var20;
            }
         };
      } else {
         var2 = new IClass.IMethod() {
            @Override
            public IClass.IAnnotation[] getAnnotations() {
               return var20;
            }

            @Override
            public Access getAccess() {
               return var19;
            }

            @Override
            public boolean isStatic() {
               return Mod.isStatic(var1.getAccessFlags());
            }

            @Override
            public boolean isAbstract() {
               return Mod.isAbstract(var1.getAccessFlags());
            }

            @Override
            public IClass getReturnType() {
               return var5;
            }

            @Override
            public String getName() {
               return var3;
            }

            @Override
            public IClass[] getParameterTypes2() {
               return var6;
            }

            @Override
            public boolean isVarargs() {
               return Mod.isVarargs(var1.getAccessFlags());
            }

            @Override
            public IClass[] getThrownExceptions2() {
               return var18;
            }
         };
      }

      this.resolvedMethods.put(var1, var2);
      return var2;
   }

   private IClass.IField resolveField(final ClassFile.FieldInfo var1) throws ClassNotFoundException {
      IClass.IField var2 = this.resolvedFields.get(var1);
      if (var2 != null) {
         return var2;
      }

      final String var3 = var1.getName(this.classFile);
      String var4 = var1.getDescriptor(this.classFile);
      final IClass var5 = this.resolveClass(var4);
      ClassFile.ConstantValueAttribute var6 = null;

      for (ClassFile.AttributeInfo var10 : var1.getAttributes()) {
         if (var10 instanceof ClassFile.ConstantValueAttribute) {
            var6 = (ClassFile.ConstantValueAttribute)var10;
            break;
         }
      }

      final Object var13 = var6 == null ? IClass.NOT_CONSTANT : var6.getConstantValue(this.classFile).getValue(this.classFile);
      final Access var14 = accessFlags2Access(var1.getAccessFlags());

      final IClass.IAnnotation[] var15;
      try {
         var15 = this.toIAnnotations(var1.getAnnotations(true));
      } catch (CompileException var11) {
         throw new InternalCompilerException(var11.getMessage(), var11);
      }

      var2 = new IClass.IField() {
         @Override
         public Object getConstantValue() {
            return var13;
         }

         @Override
         public String getName() {
            return var3;
         }

         @Override
         public IClass getType() {
            return var5;
         }

         @Override
         public boolean isStatic() {
            return Mod.isStatic(var1.getAccessFlags());
         }

         @Override
         public Access getAccess() {
            return var14;
         }

         @Override
         public IClass.IAnnotation[] getAnnotations() {
            return var15;
         }
      };
      this.resolvedFields.put(var1, var2);
      return var2;
   }

   private static Access accessFlags2Access(short var0) {
      return Mod.isPublicAccess(var0)
         ? Access.PUBLIC
         : (Mod.isProtectedAccess(var0) ? Access.PROTECTED : (Mod.isPrivateAccess(var0) ? Access.PRIVATE : Access.DEFAULT));
   }
}
