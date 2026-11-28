package org.codehaus.janino;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.logging.Logger;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.commons.nullanalysis.Nullable;

public abstract class IClass implements ITypeVariableOrIClass {
   private static final Logger LOGGER = Logger.getLogger(IClass.class.getName());
   public static final Object NOT_CONSTANT = new Object() {
      @Override
      public String toString() {
         return "NOT_CONSTANT";
      }
   };
   public static final IClass NULL = new IClass() {
      @Override
      protected ITypeVariable[] getITypeVariables2() {
         return new ITypeVariable[0];
      }

      @Nullable
      @Override
      protected IClass getComponentType2() {
         return null;
      }

      @Override
      protected IClass[] getDeclaredIClasses2() {
         return new IClass[0];
      }

      @Override
      protected IClass.IConstructor[] getDeclaredIConstructors2() {
         return new IClass.IConstructor[0];
      }

      @Override
      protected IClass.IField[] getDeclaredIFields2() {
         return new IClass.IField[0];
      }

      @Override
      protected IClass.IMethod[] getDeclaredIMethods2() {
         return new IClass.IMethod[0];
      }

      @Nullable
      @Override
      protected IClass getDeclaringIClass2() {
         return null;
      }

      @Override
      protected String getDescriptor2() {
         return "";
      }

      @Override
      protected IClass[] getInterfaces2() {
         return new IClass[0];
      }

      @Nullable
      @Override
      protected IClass getOuterIClass2() {
         return null;
      }

      @Nullable
      @Override
      protected IClass getSuperclass2() {
         return null;
      }

      @Override
      public boolean isAbstract() {
         return false;
      }

      @Override
      public boolean isArray() {
         return false;
      }

      @Override
      public boolean isFinal() {
         return true;
      }

      @Override
      public boolean isEnum() {
         return false;
      }

      @Override
      public boolean isInterface() {
         return false;
      }

      @Override
      public boolean isPrimitive() {
         return true;
      }

      @Override
      public Access getAccess() {
         return Access.PUBLIC;
      }

      @Override
      public boolean isPrimitiveNumeric() {
         return false;
      }

      @Override
      public String toString() {
         return "(null type)";
      }
   };
   public static final IClass VOID = new IClass.PrimitiveIClass("V");
   public static final IClass BYTE = new IClass.PrimitiveIClass("B");
   public static final IClass CHAR = new IClass.PrimitiveIClass("C");
   public static final IClass DOUBLE = new IClass.PrimitiveIClass("D");
   public static final IClass FLOAT = new IClass.PrimitiveIClass("F");
   public static final IClass INT = new IClass.PrimitiveIClass("I");
   public static final IClass LONG = new IClass.PrimitiveIClass("J");
   public static final IClass SHORT = new IClass.PrimitiveIClass("S");
   public static final IClass BOOLEAN = new IClass.PrimitiveIClass("Z");
   @Nullable
   private ITypeVariable[] iTypeVariablesCache;
   @Nullable
   private IClass.IConstructor[] declaredIConstructorsCache;
   @Nullable
   private IClass.IMethod[] declaredIMethodsCache;
   @Nullable
   private Map<String, Object> declaredIMethodCache;
   @Nullable
   private IClass.IMethod[] iMethodCache;
   private static final IClass.IMethod[] NO_IMETHODS = new IClass.IMethod[0];
   @Nullable
   private Map<String, IClass.IField> declaredIFieldsCache;
   @Nullable
   private IClass[] declaredIClassesCache;
   private boolean declaringIClassIsCached;
   @Nullable
   private IClass declaringIClassCache;
   private boolean outerIClassIsCached;
   @Nullable
   private IClass outerIClassCache;
   private boolean superclassIsCached;
   @Nullable
   private IClass superclassCache;
   @Nullable
   private IClass[] interfacesCache;
   @Nullable
   private String descriptorCache;
   private boolean componentTypeIsCached;
   @Nullable
   private IClass componentTypeCache;
   private static final Set<String> PRIMITIVE_WIDENING_CONVERSIONS = new HashSet<>();
   private final Map<String, IClass[]> memberTypeCache = new HashMap<>();
   private static final IClass[] ZERO_ICLASSES;
   @Nullable
   private IClass.IAnnotation[] iAnnotationsCache;
   public static final IClass.IAnnotation[] NO_ANNOTATIONS;

   public final ITypeVariable[] getITypeVariables() throws CompileException {
      return this.iTypeVariablesCache != null ? this.iTypeVariablesCache : (this.iTypeVariablesCache = this.getITypeVariables2());
   }

   protected abstract ITypeVariable[] getITypeVariables2() throws CompileException;

   public final IClass.IConstructor[] getDeclaredIConstructors() {
      return this.declaredIConstructorsCache != null ? this.declaredIConstructorsCache : (this.declaredIConstructorsCache = this.getDeclaredIConstructors2());
   }

   protected abstract IClass.IConstructor[] getDeclaredIConstructors2();

   public final IClass.IMethod[] getDeclaredIMethods() {
      return this.declaredIMethodsCache != null ? this.declaredIMethodsCache : (this.declaredIMethodsCache = this.getDeclaredIMethods2());
   }

   protected abstract IClass.IMethod[] getDeclaredIMethods2();

   public final IClass.IMethod[] getDeclaredIMethods(String var1) {
      Map var2 = this.declaredIMethodCache;
      if (var2 == null) {
         IClass.IMethod[] var3 = this.getDeclaredIMethods();
         var2 = new HashMap();

         for (IClass.IMethod var7 : var3) {
            String var8 = var7.getName();
            Object var9 = var2.get(var8);
            if (var9 == null) {
               var2.put(var8, var7);
            } else if (var9 instanceof IClass.IMethod) {
               ArrayList var10 = new ArrayList();
               var10.add((IClass.IMethod)var9);
               var10.add(var7);
               var2.put(var8, var10);
            } else {
               List var16 = (List)var9;
               var16.add(var7);
            }
         }

         for (Entry var13 : var2.entrySet()) {
            Object var14 = var13.getValue();
            if (var14 instanceof IClass.IMethod) {
               var13.setValue(new IClass.IMethod[]{(IClass.IMethod)var14});
            } else {
               List var15 = (List)var14;
               var13.setValue(var15.toArray(new IClass.IMethod[var15.size()]));
            }
         }

         this.declaredIMethodCache = var2;
      }

      IClass.IMethod[] var11 = (IClass.IMethod[])var2.get(var1);
      return var11 == null ? NO_IMETHODS : var11;
   }

   public final IClass.IMethod[] getIMethods() throws CompileException {
      if (this.iMethodCache != null) {
         return this.iMethodCache;
      }

      ArrayList var1 = new ArrayList();
      this.getIMethods(var1);
      return this.iMethodCache = var1.toArray(new IClass.IMethod[var1.size()]);
   }

   private void getIMethods(List<IClass.IMethod> var1) throws CompileException {
      IClass.IMethod[] var2 = this.getDeclaredIMethods();

      label38:
      for (IClass.IMethod var6 : var2) {
         MethodDescriptor var7 = var6.getDescriptor();
         String var8 = var6.getName();

         for (IClass.IMethod var10 : var1) {
            if (var8.equals(var10.getName()) && var7.equals(var10.getDescriptor())) {
               continue label38;
            }
         }

         var1.add(var6);
      }

      IClass var11 = this.getSuperclass();
      if (var11 != null) {
         var11.getIMethods(var1);
      }

      for (IClass var15 : this.getInterfaces()) {
         var15.getIMethods(var1);
      }
   }

   public final boolean hasIMethod(String var1, IClass[] var2) throws CompileException {
      return this.findIMethod(var1, var2) != null;
   }

   @Nullable
   public final IClass.IMethod findIMethod(String var1, IClass[] var2) throws CompileException {
      IClass.IMethod var3 = null;

      for (IClass.IMethod var7 : this.getDeclaredIMethods(var1)) {
         if (Arrays.equals(var7.getParameterTypes(), var2) && (var3 == null || var3.getReturnType().isAssignableFrom(var7.getReturnType()))) {
            var3 = var7;
         }
      }

      if (var3 != null) {
         return var3;
      }

      IClass var9 = this.getSuperclass();
      if (var9 != null) {
         IClass.IMethod var11 = var9.findIMethod(var1, var2);
         if (var11 != null) {
            return var11;
         }
      }

      IClass[] var10 = this.getInterfaces();

      for (IClass var15 : var10) {
         IClass.IMethod var8 = var15.findIMethod(var1, var2);
         if (var8 != null) {
            return var8;
         }
      }

      return null;
   }

   @Nullable
   public final IClass.IConstructor findIConstructor(IClass[] var1) throws CompileException {
      IClass.IConstructor[] var2 = this.getDeclaredIConstructors();

      for (IClass.IConstructor var6 : var2) {
         if (Arrays.equals(var6.getParameterTypes(), var1)) {
            return var6;
         }
      }

      return null;
   }

   public final IClass.IField[] getDeclaredIFields() {
      Collection var1 = this.getDeclaredIFieldsCache().values();
      return var1.toArray(new IClass.IField[var1.size()]);
   }

   private Map<String, IClass.IField> getDeclaredIFieldsCache() {
      if (this.declaredIFieldsCache != null) {
         return this.declaredIFieldsCache;
      }

      IClass.IField[] var1 = this.getDeclaredIFields2();
      LinkedHashMap var2 = new LinkedHashMap();

      for (IClass.IField var6 : var1) {
         var2.put(var6.getName(), var6);
      }

      return this.declaredIFieldsCache = var2;
   }

   @Nullable
   public final IClass.IField getDeclaredIField(String var1) {
      return this.getDeclaredIFieldsCache().get(var1);
   }

   protected void clearIFieldCaches() {
      this.declaredIFieldsCache = null;
   }

   protected abstract IClass.IField[] getDeclaredIFields2();

   public IClass.IField[] getSyntheticIFields() {
      return new IClass.IField[0];
   }

   public final IClass[] getDeclaredIClasses() throws CompileException {
      return this.declaredIClassesCache != null ? this.declaredIClassesCache : (this.declaredIClassesCache = this.getDeclaredIClasses2());
   }

   protected abstract IClass[] getDeclaredIClasses2() throws CompileException;

   @Nullable
   public final IClass getDeclaringIClass() throws CompileException {
      if (!this.declaringIClassIsCached) {
         this.declaringIClassCache = this.getDeclaringIClass2();
         this.declaringIClassIsCached = true;
      }

      return this.declaringIClassCache;
   }

   @Nullable
   protected abstract IClass getDeclaringIClass2() throws CompileException;

   @Nullable
   public final IClass getOuterIClass() throws CompileException {
      if (this.outerIClassIsCached) {
         return this.outerIClassCache;
      }

      this.outerIClassIsCached = true;
      return this.outerIClassCache = this.getOuterIClass2();
   }

   @Nullable
   protected abstract IClass getOuterIClass2() throws CompileException;

   @Nullable
   public final IClass getSuperclass() throws CompileException {
      if (this.superclassIsCached) {
         return this.superclassCache;
      }

      IClass var1 = this.getSuperclass2();
      if (var1 != null && rawTypeOf(var1).isSubclassOf(this)) {
         throw new CompileException("Class circularity detected for \"" + Descriptor.toClassName(this.getDescriptor()) + "\"", null);
      }

      this.superclassIsCached = true;
      return this.superclassCache = var1;
   }

   @Nullable
   protected abstract IClass getSuperclass2() throws CompileException;

   public abstract Access getAccess();

   public abstract boolean isFinal();

   public final IClass[] getInterfaces() throws CompileException {
      if (this.interfacesCache != null) {
         return this.interfacesCache;
      }

      IClass[] var1 = this.getInterfaces2();

      for (IClass var5 : var1) {
         if (var5.implementsInterface(this)) {
            throw new CompileException("Interface circularity detected for \"" + Descriptor.toClassName(this.getDescriptor()) + "\"", null);
         }
      }

      return this.interfacesCache = var1;
   }

   protected abstract IClass[] getInterfaces2() throws CompileException;

   public abstract boolean isAbstract();

   public final String getDescriptor() {
      return this.descriptorCache != null ? this.descriptorCache : (this.descriptorCache = this.getDescriptor2());
   }

   protected abstract String getDescriptor2();

   public static String[] getDescriptors(IClass[] var0) {
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].getDescriptor();
      }

      return var1;
   }

   public abstract boolean isEnum();

   public abstract boolean isInterface();

   public abstract boolean isArray();

   public abstract boolean isPrimitive();

   public abstract boolean isPrimitiveNumeric();

   @Nullable
   public final IClass getComponentType() {
      if (this.componentTypeIsCached) {
         return this.componentTypeCache;
      }

      this.componentTypeCache = this.getComponentType2();
      this.componentTypeIsCached = true;
      return this.componentTypeCache;
   }

   @Nullable
   protected abstract IClass getComponentType2();

   @Override
   public String toString() {
      String var1 = Descriptor.toClassName(this.getDescriptor());
      if (var1.startsWith("java.lang.") && var1.indexOf(46, 10) == -1) {
         var1 = var1.substring(10);
      }

      return var1;
   }

   public boolean isAssignableFrom(IClass var1) throws CompileException {
      if (this == var1) {
         return true;
      }

      String var2 = var1.getDescriptor() + this.getDescriptor();
      if (var2.length() == 2 && PRIMITIVE_WIDENING_CONVERSIONS.contains(var2)) {
         return true;
      }

      if (var1.isSubclassOf(this)) {
         return true;
      }

      if (var1.implementsInterface(this)) {
         return true;
      }

      if (var1 == NULL && !this.isPrimitive()) {
         return true;
      }

      if (var1.isInterface() && this.getDescriptor().equals("Ljava/lang/Object;")) {
         return true;
      }

      if (var1.isArray()) {
         if (this.getDescriptor().equals("Ljava/lang/Object;")) {
            return true;
         }

         if (this.getDescriptor().equals("Ljava/lang/Cloneable;")) {
            return true;
         }

         if (this.getDescriptor().equals("Ljava/io/Serializable;")) {
            return true;
         }

         if (this.isArray()) {
            IClass var4 = this.getComponentType();
            IClass var3 = var1.getComponentType();
            assert var4 != null;
            assert var3 != null;
            if (!var4.isPrimitive() && var4.isAssignableFrom(var3)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean isSubclassOf(IClass var1) throws CompileException {
      for (IClass var2 = this.getSuperclass(); var2 != null; var2 = var2.getSuperclass()) {
         if (var2 == var1) {
            return true;
         }
      }

      return false;
   }

   public boolean implementsInterface(IClass var1) throws CompileException {
      for (IClass var2 = this; var2 != null; var2 = var2.getSuperclass()) {
         IClass[] var3 = var2.getInterfaces();

         for (IClass var7 : var3) {
            if (var7 == var1 || var7.implementsInterface(var1)) {
               return true;
            }
         }
      }

      return false;
   }

   IClass[] findMemberType(@Nullable String var1) throws CompileException {
      IClass[] var2 = this.memberTypeCache.get(var1);
      if (var2 == null) {
         HashSet var3 = new HashSet();
         this.findMemberType(var1, var3);
         var2 = var3.isEmpty() ? ZERO_ICLASSES : var3.toArray(new IClass[var3.size()]);
         this.memberTypeCache.put(var1, var2);
      }

      return var2;
   }

   private void findMemberType(@Nullable String var1, Collection<IClass> var2) throws CompileException {
      IClass[] var3 = this.getDeclaredIClasses();
      if (var1 == null) {
         var2.addAll(Arrays.asList(var3));
      } else {
         String var4 = Descriptor.fromClassName(Descriptor.toClassName(this.getDescriptor()) + '$' + var1);

         for (IClass var8 : var3) {
            if (var8.getDescriptor().equals(var4)) {
               var2.add(var8);
               return;
            }
         }
      }

      IClass var9 = this.getSuperclass();
      if (var9 != null) {
         var9.findMemberType(var1, var2);
      }

      for (IClass var15 : this.getInterfaces()) {
         var15.findMemberType(var1, var2);
      }

      var9 = this.getDeclaringIClass();
      IClass var13 = this.getOuterIClass();
      if (var9 != null) {
         var9.findMemberType(var1, var2);
      }

      if (var13 != null && var13 != var9) {
         var13.findMemberType(var1, var2);
      }
   }

   public final IClass.IAnnotation[] getIAnnotations() throws CompileException {
      return this.iAnnotationsCache != null ? this.iAnnotationsCache : (this.iAnnotationsCache = this.getIAnnotations2());
   }

   protected IClass.IAnnotation[] getIAnnotations2() throws CompileException {
      return NO_ANNOTATIONS;
   }

   public void invalidateMethodCaches() {
      this.declaredIMethodsCache = null;
      this.declaredIMethodCache = null;
   }

   public static IClass rawTypeOf(IType var0) {
      while (var0 instanceof IParameterizedType) {
         var0 = ((IParameterizedType)var0).getRawType();
      }

      assert var0 instanceof IClass;
      return (IClass)var0;
   }

   static {
      String[] var0 = new String[]{"BS", "BI", "SI", "CI", "BJ", "SJ", "CJ", "IJ", "BF", "SF", "CF", "IF", "JF", "BD", "SD", "CD", "ID", "JD", "FD"};

      for (String var4 : var0) {
         PRIMITIVE_WIDENING_CONVERSIONS.add(var4);
      }

      ZERO_ICLASSES = new IClass[0];
      NO_ANNOTATIONS = new IClass.IAnnotation[0];
   }

   public interface IAnnotation {
      IType getAnnotationType() throws CompileException;

      Object getElementValue(String var1) throws CompileException;
   }

   public abstract class IConstructor extends IClass.IInvocable {
      @Override
      public MethodDescriptor getDescriptor2() throws CompileException {
         IClass[] var1 = this.getParameterTypes();
         IClass var2 = IClass.this.getOuterIClass();
         if (var2 != null) {
            IClass[] var3 = new IClass[var1.length + 1];
            var3[0] = var2;
            System.arraycopy(var1, 0, var3, 1, var1.length);
            var1 = var3;
         }

         String[] var4 = IClass.getDescriptors(var1);
         if (this.getDeclaringIClass().isEnum()) {
            String[] var5 = new String[var4.length + 2];
            var5[0] = "Ljava/lang/String;";
            var5[1] = "I";
            System.arraycopy(var4, 0, var5, 2, var4.length);
            var4 = var5;
         }

         return new MethodDescriptor("V", var4);
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder(this.getDeclaringIClass().toString());
         var1.append('(');

         try {
            IClass[] var2 = this.getParameterTypes();

            for (int var3 = 0; var3 < var2.length; var3++) {
               if (var3 > 0) {
                  var1.append(", ");
               }

               var1.append(var2[var3].toString());
            }
         } catch (CompileException var4) {
            var1.append("<invalid type>");
         }

         var1.append(')');
         return var1.toString();
      }
   }

   public abstract class IField implements IClass.IMember {
      @Override
      public abstract Access getAccess();

      @Override
      public IClass getDeclaringIClass() {
         return IClass.this;
      }

      public abstract boolean isStatic();

      public abstract IClass getType() throws CompileException;

      public abstract String getName();

      public String getDescriptor() throws CompileException {
         return IClass.rawTypeOf(this.getType()).getDescriptor();
      }

      @Nullable
      public abstract Object getConstantValue() throws CompileException;

      @Override
      public String toString() {
         return this.getDeclaringIClass().toString() + "." + this.getName();
      }
   }

   public abstract class IInvocable implements IClass.IMember {
      private boolean argsNeedAdjust;
      @Nullable
      private IClass[] parameterTypesCache;
      @Nullable
      private MethodDescriptor descriptorCache;
      @Nullable
      private IClass[] thrownExceptionsCache;

      public void setArgsNeedAdjust(boolean var1) {
         this.argsNeedAdjust = var1;
      }

      public boolean argsNeedAdjust() {
         return this.argsNeedAdjust;
      }

      public abstract boolean isVarargs();

      @Override
      public IClass getDeclaringIClass() {
         return IClass.this;
      }

      public final IClass[] getParameterTypes() throws CompileException {
         return this.parameterTypesCache != null ? this.parameterTypesCache : (this.parameterTypesCache = this.getParameterTypes2());
      }

      public abstract IClass[] getParameterTypes2() throws CompileException;

      public final MethodDescriptor getDescriptor() throws CompileException {
         return this.descriptorCache != null ? this.descriptorCache : (this.descriptorCache = this.getDescriptor2());
      }

      public abstract MethodDescriptor getDescriptor2() throws CompileException;

      public final IClass[] getThrownExceptions() throws CompileException {
         return this.thrownExceptionsCache != null ? this.thrownExceptionsCache : (this.thrownExceptionsCache = this.getThrownExceptions2());
      }

      public abstract IClass[] getThrownExceptions2() throws CompileException;

      public boolean isMoreSpecificThan(IClass.IInvocable var1) throws CompileException {
         IClass.LOGGER.entering(null, "isMoreSpecificThan", var1);
         boolean var2;
         if ((var2 = var1.isVarargs()) != this.isVarargs()) {
            return var2;
         }

         if (!var2) {
            IClass[] var14 = this.getParameterTypes();
            IClass[] var15 = var1.getParameterTypes();

            for (int var17 = 0; var17 < var14.length; var17++) {
               if (!var15[var17].isAssignableFrom(var14[var17])) {
                  IClass.LOGGER.exiting(null, "isMoreSpecificThan", false);
                  return false;
               }
            }

            boolean var18 = !Arrays.equals(var14, var15);
            IClass.LOGGER.exiting(null, "isMoreSpecificThan", var18);
            return var18;
         } else {
            IClass[] var3 = this.getParameterTypes();
            IClass[] var4 = var1.getParameterTypes();
            if (var3.length >= var4.length) {
               IClass[] var5 = var3;
               IClass[] var6 = var4;
               int var7 = var5.length;
               int var8 = var6.length;
               IClass[] var9 = var6;
               int var10 = var8 - 1;

               for (int var11 = 0; var11 < var10; var11++) {
                  if (!var9[var11].isAssignableFrom(var5[var11])) {
                     return false;
                  }
               }

               IClass var24 = var9[var10].getComponentType();
               assert var24 != null;
               int var12 = var7 - 1;

               for (int var13 = var10; var13 < var12; var13++) {
                  if (!var24.isAssignableFrom(var5[var13])) {
                     return false;
                  }
               }

               if (!var24.isAssignableFrom(var5[var12])) {
                  return false;
               }
            } else {
               IClass[] var19 = var3;
               IClass[] var16 = var4;
               int var20 = var16.length;
               int var21 = var19.length;
               IClass[] var22 = var16;
               int var23 = var21 - 1;

               for (int var25 = 0; var25 < var23; var25++) {
                  if (!var22[var25].isAssignableFrom(var19[var25])) {
                     return false;
                  }
               }

               IClass var26 = var19[var23].getComponentType();
               assert var26 != null;
               int var27 = var20 - 1;

               for (int var28 = var23; var28 < var27; var28++) {
                  if (!var22[var28].isAssignableFrom(var26)) {
                     return false;
                  }
               }

               IClass var29 = var22[var27].getComponentType();
               assert var29 != null;
               if (!var29.isAssignableFrom(var26)) {
                  return false;
               }
            }

            return true;
         }
      }

      public boolean isLessSpecificThan(IClass.IInvocable var1) throws CompileException {
         return var1.isMoreSpecificThan(this);
      }

      @Override
      public abstract String toString();
   }

   public interface IMember {
      Access getAccess();

      IClass.IAnnotation[] getAnnotations();

      IClass getDeclaringIClass();
   }

   public abstract class IMethod extends IClass.IInvocable {
      public abstract boolean isStatic();

      public abstract boolean isAbstract();

      public abstract IClass getReturnType() throws CompileException;

      public abstract String getName();

      @Override
      public MethodDescriptor getDescriptor2() throws CompileException {
         return new MethodDescriptor(this.getReturnType().getDescriptor(), IClass.getDescriptors(this.getParameterTypes()));
      }

      @Override
      public boolean isMoreSpecificThan(IClass.IInvocable var1) throws CompileException {
         return super.isMoreSpecificThan(var1)
            || !this.getReturnType().isAssignableFrom(((IClass.IMethod)var1).getReturnType())
               && ((IClass.IMethod)var1).getReturnType().isAssignableFrom(this.getReturnType());
      }

      @Override
      public boolean isLessSpecificThan(IClass.IInvocable var1) throws CompileException {
         return super.isLessSpecificThan(var1)
            || !((IClass.IMethod)var1).getReturnType().isAssignableFrom(this.getReturnType())
               && this.getReturnType().isAssignableFrom(((IClass.IMethod)var1).getReturnType());
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getAccess().toString()).append(' ');
         if (this.isStatic()) {
            var1.append("static ");
         }

         if (this.isAbstract()) {
            var1.append("abstract ");
         }

         try {
            var1.append(this.getReturnType().toString());
         } catch (CompileException var4) {
            var1.append("<invalid type>");
         }

         var1.append(' ');
         var1.append(this.getDeclaringIClass().toString());
         var1.append('.');
         var1.append(this.getName());
         var1.append('(');

         try {
            IClass[] var2 = this.getParameterTypes();

            for (int var3 = 0; var3 < var2.length; var3++) {
               if (var3 > 0) {
                  var1.append(", ");
               }

               var1.append(var2[var3].toString());
            }
         } catch (CompileException var6) {
            var1.append("<invalid type>");
         }

         var1.append(')');

         try {
            IClass[] var7 = this.getThrownExceptions();
            if (var7.length > 0) {
               var1.append(" throws ").append(var7[0]);

               for (int var8 = 1; var8 < var7.length; var8++) {
                  var1.append(", ").append(var7[var8]);
               }
            }
         } catch (CompileException var5) {
            var1.append("<invalid thrown exception type>");
         }

         return var1.toString();
      }
   }

   private static class PrimitiveIClass extends IClass {
      private final String fieldDescriptor;

      PrimitiveIClass(String var1) {
         this.fieldDescriptor = var1;
      }

      @Override
      protected ITypeVariable[] getITypeVariables2() {
         return new ITypeVariable[0];
      }

      @Nullable
      @Override
      protected IClass getComponentType2() {
         return null;
      }

      @Override
      protected IClass[] getDeclaredIClasses2() {
         return new IClass[0];
      }

      @Override
      protected IClass.IConstructor[] getDeclaredIConstructors2() {
         return new IClass.IConstructor[0];
      }

      @Override
      protected IClass.IField[] getDeclaredIFields2() {
         return new IClass.IField[0];
      }

      @Override
      protected IClass.IMethod[] getDeclaredIMethods2() {
         return new IClass.IMethod[0];
      }

      @Nullable
      @Override
      protected IClass getDeclaringIClass2() {
         return null;
      }

      @Override
      protected String getDescriptor2() {
         return this.fieldDescriptor;
      }

      @Override
      protected IClass[] getInterfaces2() {
         return new IClass[0];
      }

      @Nullable
      @Override
      protected IClass getOuterIClass2() {
         return null;
      }

      @Nullable
      @Override
      protected IClass getSuperclass2() {
         return null;
      }

      @Override
      public boolean isAbstract() {
         return false;
      }

      @Override
      public boolean isArray() {
         return false;
      }

      @Override
      public boolean isFinal() {
         return true;
      }

      @Override
      public boolean isEnum() {
         return false;
      }

      @Override
      public boolean isInterface() {
         return false;
      }

      @Override
      public boolean isPrimitive() {
         return true;
      }

      @Override
      public Access getAccess() {
         return Access.PUBLIC;
      }

      @Override
      public boolean isPrimitiveNumeric() {
         return Descriptor.isPrimitiveNumeric(this.fieldDescriptor);
      }
   }
}
