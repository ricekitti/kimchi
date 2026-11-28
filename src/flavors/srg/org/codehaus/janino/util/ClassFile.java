package org.codehaus.janino.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UTFDataFormatException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.commons.nullanalysis.Nullable;
import org.codehaus.janino.Descriptor;
import org.codehaus.janino.MethodDescriptor;
import org.codehaus.janino.Mod;

public class ClassFile implements Annotatable {
   private static final int CLASS_FILE_MAGIC = -889275714;
   public static final short MAJOR_VERSION_JDK_1_1 = 45;
   public static final short MINOR_VERSION_JDK_1_1 = 3;
   public static final short MAJOR_VERSION_JDK_1_2 = 46;
   public static final short MINOR_VERSION_JDK_1_2 = 0;
   public static final short MAJOR_VERSION_JDK_1_3 = 47;
   public static final short MINOR_VERSION_JDK_1_3 = 0;
   public static final short MAJOR_VERSION_JDK_1_4 = 48;
   public static final short MINOR_VERSION_JDK_1_4 = 0;
   public static final short MAJOR_VERSION_JDK_1_5 = 49;
   public static final short MINOR_VERSION_JDK_1_5 = 0;
   public static final short MAJOR_VERSION_JDK_1_6 = 50;
   public static final short MINOR_VERSION_JDK_1_6 = 0;
   public static final short MAJOR_VERSION_JDK_1_7 = 51;
   public static final short MINOR_VERSION_JDK_1_7 = 0;
   public static final short MAJOR_VERSION_JDK_1_8 = 52;
   public static final short MINOR_VERSION_JDK_1_8 = 0;
   public static final short MAJOR_VERSION_JDK_1_9 = 53;
   public static final short MINOR_VERSION_JDK_1_9 = 0;
   public static final short MAJOR_VERSION_JDK_1_10 = 54;
   public static final short MINOR_VERSION_JDK_1_10 = 0;
   public static final short MAJOR_VERSION_JDK_1_11 = 55;
   public static final short MINOR_VERSION_JDK_1_11 = 0;
   public static final short MAJOR_VERSION_JDK_1_12 = 56;
   public static final short MINOR_VERSION_JDK_1_12 = 0;
   private short majorVersion;
   private short minorVersion;
   private final List<ClassFile.ConstantPoolInfo> constantPool;
   public final short accessFlags;
   public final short thisClass;
   public final short superclass;
   public final short[] interfaces;
   public final List<ClassFile.FieldInfo> fieldInfos;
   public final List<ClassFile.MethodInfo> methodInfos;
   private final List<ClassFile.AttributeInfo> attributes;
   private final Map<ClassFile.ConstantPoolInfo, Short> constantPoolMap;

   public ClassFile(short var1, String var2, @Nullable String var3, String[] var4) {
      String var5 = System.getProperty("java.class.version");
      Matcher var6 = Pattern.compile("(\\d+)\\.(\\d+)").matcher(var5);
      if (!var6.matches()) {
         throw new AssertionError("Unrecognized JVM class file version \"" + var5 + "\"");
      }

      this.majorVersion = Short.parseShort(var6.group(1));
      this.minorVersion = Short.parseShort(var6.group(2));
      this.constantPool = new ArrayList<>();
      this.constantPool.add(null);
      this.constantPoolMap = new HashMap<>();
      if ((var1 & 512) != 0) {
         assert (var1 & 17456) == 1024 : Integer.toString(var1 & 65535, 16);
      }

      if ((var1 & 512) == 0) {
         assert (var1 & 8192) == 0 && (var1 & 1040) != 1040 : Integer.toString(var1 & 65535, 16);
      }

      this.accessFlags = var1;
      this.thisClass = this.addConstantClassInfo(var2);
      this.superclass = var3 == null ? 0 : this.addConstantClassInfo(var3);
      this.interfaces = new short[var4.length];

      for (int var7 = 0; var7 < var4.length; var7++) {
         this.interfaces[var7] = this.addConstantClassInfo(var4[var7]);
      }

      this.fieldInfos = new ArrayList<>();
      this.methodInfos = new ArrayList<>();
      this.attributes = new ArrayList<>();
   }

   public void addSourceFileAttribute(String var1) {
      this.attributes.add(new ClassFile.SourceFileAttribute(this.addConstantUtf8Info("SourceFile"), this.addConstantUtf8Info(var1)));
   }

   public void addDeprecatedAttribute() {
      this.attributes.add(new ClassFile.DeprecatedAttribute(this.addConstantUtf8Info("Deprecated")));
   }

   @Nullable
   public ClassFile.InnerClassesAttribute getInnerClassesAttribute() {
      return (ClassFile.InnerClassesAttribute)this.findAttribute(this.attributes, "InnerClasses");
   }

   @Nullable
   public ClassFile.SignatureAttribute getSignatureAttribute() {
      return (ClassFile.SignatureAttribute)this.findAttribute(this.attributes, "Signature");
   }

   @Nullable
   private ClassFile.AttributeInfo findAttribute(List<ClassFile.AttributeInfo> var1, String var2) throws ClassFormatError {
      Short var3 = this.constantPoolMap.get(new ClassFile.ConstantUtf8Info(var2));
      if (var3 == null) {
         return null;
      }

      ClassFile.AttributeInfo var4 = null;

      for (ClassFile.AttributeInfo var6 : var1) {
         if (var6.nameIndex == var3) {
            if (var4 != null) {
               throw new ClassFile.ClassFileException("Duplicate \"" + var2 + "\" attribute");
            }

            var4 = var6;
         }
      }

      return var4;
   }

   public void addInnerClassesAttributeEntry(ClassFile.InnerClassesAttribute.Entry var1) {
      ClassFile.InnerClassesAttribute var2 = this.getInnerClassesAttribute();
      if (var2 == null) {
         var2 = new ClassFile.InnerClassesAttribute(this.addConstantUtf8Info("InnerClasses"));
         this.attributes.add(var2);
      }

      var2.getEntries().add(var1);
   }

   @Nullable
   private ClassFile.AnnotationsAttribute getAnnotationsAttribute(boolean var1, List<ClassFile.AttributeInfo> var2) {
      String var3 = var1 ? "RuntimeVisibleAnnotations" : "RuntimeInvisibleAnnotations";
      return (ClassFile.AnnotationsAttribute)this.findAttribute(var2, var3);
   }

   @Override
   public ClassFile.Annotation[] getAnnotations(boolean var1) {
      ClassFile.AnnotationsAttribute var2 = this.getAnnotationsAttribute(var1, this.attributes);
      return var2 == null ? new ClassFile.Annotation[0] : var2.annotations.toArray(new ClassFile.Annotation[var2.annotations.size()]);
   }

   @Override
   public void addAnnotationsAttributeEntry(boolean var1, String var2, Map<Short, ClassFile.ElementValue> var3) {
      this.addAnnotationsAttributeEntry(var1, var2, var3, this.attributes);
   }

   private void addAnnotationsAttributeEntry(boolean var1, String var2, Map<Short, ClassFile.ElementValue> var3, List<ClassFile.AttributeInfo> var4) {
      ClassFile.AnnotationsAttribute var5 = this.getAnnotationsAttribute(var1, var4);
      if (var5 == null) {
         String var6 = var1 ? "RuntimeVisibleAnnotations" : "RuntimeInvisibleAnnotations";
         var5 = new ClassFile.AnnotationsAttribute(this.addConstantUtf8Info(var6));
         var4.add(var5);
      }

      var5.getAnnotations().add(new ClassFile.Annotation(this.addConstantUtf8Info(var2), var3));
   }

   public ClassFile(InputStream var1) throws IOException {
      DataInputStream var2 = var1 instanceof DataInputStream ? (DataInputStream)var1 : new DataInputStream(var1);
      int var3 = var2.readInt();
      if (var3 != -889275714) {
         throw new ClassFile.ClassFileException("Invalid magic number");
      }

      this.minorVersion = var2.readShort();
      this.majorVersion = var2.readShort();
      this.constantPool = new ArrayList<>();
      this.constantPoolMap = new HashMap<>();
      this.loadConstantPool(var2);
      this.accessFlags = var2.readShort();
      this.thisClass = var2.readShort();
      this.superclass = var2.readShort();
      this.interfaces = readShortArray(var2);
      this.fieldInfos = Collections.unmodifiableList(this.loadFields(var2));
      this.methodInfos = Collections.unmodifiableList(this.loadMethods(var2));
      this.attributes = Collections.unmodifiableList(this.loadAttributes(var2));
   }

   public String getThisClassName() {
      return this.getConstantClassInfo(this.thisClass).getName(this).replace('/', '.');
   }

   public void setVersion(short var1, short var2) {
      this.majorVersion = var1;
      this.minorVersion = var2;
   }

   public short getMajorVersion() {
      return this.majorVersion;
   }

   public short getMinorVersion() {
      return this.minorVersion;
   }

   public short addConstantClassInfo(String var1) {
      String var2;
      if (Descriptor.isClassOrInterfaceReference(var1)) {
         var2 = Descriptor.toInternalForm(var1);
      } else {
         if (!Descriptor.isArrayReference(var1)) {
            throw new ClassFile.ClassFileException("\"" + Descriptor.toString(var1) + "\" is neither a class nor an array");
         }

         var2 = var1;
      }

      return this.addToConstantPool(new ClassFile.ConstantClassInfo(this.addConstantUtf8Info(var2)));
   }

   public short addConstantFieldrefInfo(String var1, String var2, String var3) {
      return this.addToConstantPool(new ClassFile.ConstantFieldrefInfo(this.addConstantClassInfo(var1), this.addConstantNameAndTypeInfo(var2, var3)));
   }

   public short addConstantMethodrefInfo(String var1, String var2, String var3) {
      return this.addToConstantPool(new ClassFile.ConstantMethodrefInfo(this.addConstantClassInfo(var1), this.addConstantNameAndTypeInfo(var2, var3)));
   }

   public short addConstantInterfaceMethodrefInfo(String var1, String var2, String var3) {
      return this.addToConstantPool(new ClassFile.ConstantInterfaceMethodrefInfo(this.addConstantClassInfo(var1), this.addConstantNameAndTypeInfo(var2, var3)));
   }

   public short addConstantStringInfo(String var1) {
      return this.addToConstantPool(new ClassFile.ConstantStringInfo(this.addConstantUtf8Info(var1)));
   }

   public short addConstantIntegerInfo(int var1) {
      return this.addToConstantPool(new ClassFile.ConstantIntegerInfo(var1));
   }

   public short addConstantFloatInfo(float var1) {
      return this.addToConstantPool(new ClassFile.ConstantFloatInfo(var1));
   }

   public short addConstantLongInfo(long var1) {
      return this.addToConstantPool(new ClassFile.ConstantLongInfo(var1));
   }

   public short addConstantDoubleInfo(double var1) {
      return this.addToConstantPool(new ClassFile.ConstantDoubleInfo(var1));
   }

   private short addConstantNameAndTypeInfo(String var1, String var2) {
      return this.addToConstantPool(new ClassFile.ConstantNameAndTypeInfo(this.addConstantUtf8Info(var1), this.addConstantUtf8Info(var2)));
   }

   public short addConstantUtf8Info(String var1) {
      return this.addToConstantPool(new ClassFile.ConstantUtf8Info(var1));
   }

   private short addConstantSifldInfo(Object var1) {
      if (var1 instanceof String) {
         return this.addConstantStringInfo((String)var1);
      } else if (var1 instanceof Byte || var1 instanceof Short || var1 instanceof Integer) {
         return this.addConstantIntegerInfo(((Number)var1).intValue());
      } else if (var1 instanceof Boolean) {
         return this.addConstantIntegerInfo((Boolean)var1 ? 1 : 0);
      } else if (var1 instanceof Character) {
         return this.addConstantIntegerInfo((Character)var1);
      } else if (var1 instanceof Float) {
         return this.addConstantFloatInfo((Float)var1);
      } else if (var1 instanceof Long) {
         return this.addConstantLongInfo((Long)var1);
      } else if (var1 instanceof Double) {
         return this.addConstantDoubleInfo((Double)var1);
      } else {
         throw new ClassFile.ClassFileException("Unexpected constant value type \"" + var1.getClass().getName() + "\"");
      }
   }

   private short addToConstantPool(ClassFile.ConstantPoolInfo var1) {
      Short var2 = this.constantPoolMap.get(var1);
      if (var2 != null) {
         return var2;
      }

      short var3 = (short)this.constantPool.size();
      this.constantPool.add(var1);
      if (var1.isWide()) {
         this.constantPool.add(null);
      }

      if (this.constantPool.size() > 65535) {
         throw new ClassFile.ClassFileException("Constant pool for class " + this.getThisClassName() + " has grown past JVM limit of 0xFFFF");
      }

      this.constantPoolMap.put(var1, var3);
      return var3;
   }

   public ClassFile.FieldInfo addFieldInfo(short var1, String var2, String var3, @Nullable Object var4) {
      ArrayList var5 = new ArrayList();
      if (var4 != null) {
         var5.add(new ClassFile.ConstantValueAttribute(this.addConstantUtf8Info("ConstantValue"), this.addConstantSifldInfo(var4)));
      }

      ClassFile.FieldInfo var6 = new ClassFile.FieldInfo(var1, this.addConstantUtf8Info(var2), this.addConstantUtf8Info(var3), var5);
      this.fieldInfos.add(var6);
      return var6;
   }

   public ClassFile.MethodInfo addMethodInfo(short var1, String var2, MethodDescriptor var3) {
      int var4 = Mod.isStatic(var1) ? 0 : 1;

      for (String var8 : var3.parameterFds) {
         var4 += Descriptor.size(var8);
      }

      if (var4 > 255) {
         throw new ClassFile.ClassFileException("Method \"" + var2 + "\" has too many parameters (" + var4 + ")");
      }

      ClassFile.MethodInfo var9 = new ClassFile.MethodInfo(var1, this.addConstantUtf8Info(var2), this.addConstantUtf8Info(var3.toString()), new ArrayList<>());
      this.methodInfos.add(var9);
      return var9;
   }

   public ClassFile.ConstantPoolInfo getConstantPoolInfo(short var1) {
      ClassFile.ConstantPoolInfo var2 = this.constantPool.get(65535 & var1);
      if (var2 == null) {
         throw new ClassFile.ClassFileException("Invalid constant pool index " + var1);
      } else {
         return var2;
      }
   }

   public ClassFile.ConstantClassInfo getConstantClassInfo(short var1) {
      return (ClassFile.ConstantClassInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantFieldrefInfo getConstantFieldrefInfo(short var1) {
      return (ClassFile.ConstantFieldrefInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantInterfaceMethodrefInfo getConstantInterfaceMethodrefInfo(short var1) {
      return (ClassFile.ConstantInterfaceMethodrefInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantInvokeDynamicInfo getConstantInvokeDynamicInfo(short var1) {
      return (ClassFile.ConstantInvokeDynamicInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantMethodHandleInfo getConstantMethodHandleInfo(short var1) {
      return (ClassFile.ConstantMethodHandleInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantMethodrefInfo getConstantMethodrefInfo(short var1) {
      return (ClassFile.ConstantMethodrefInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantMethodTypeInfo getConstantMethodTypeInfo(short var1) {
      return (ClassFile.ConstantMethodTypeInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantNameAndTypeInfo getConstantNameAndTypeInfo(short var1) {
      return (ClassFile.ConstantNameAndTypeInfo)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantUtf8Info getConstantUtf8Info(short var1) {
      return (ClassFile.ConstantUtf8Info)this.getConstantPoolInfo(var1);
   }

   public ClassFile.ConstantValuePoolInfo getConstantValuePoolInfo(short var1) {
      return (ClassFile.ConstantValuePoolInfo)this.getConstantPoolInfo(var1);
   }

   public int getConstantPoolSize() {
      return this.constantPool.size();
   }

   public String getConstantUtf8(short var1) {
      return this.getConstantUtf8Info(var1).s;
   }

   private static byte[] readLengthAndBytes(DataInputStream var0) throws IOException {
      byte[] var1 = new byte[var0.readInt()];
      var0.readFully(var1);
      return var1;
   }

   private static short[] readShortArray(DataInputStream var0) throws IOException {
      short[] var1 = new short[var0.readUnsignedShort()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.readShort();
      }

      return var1;
   }

   private void loadConstantPool(DataInputStream var1) throws IOException {
      this.constantPool.clear();
      this.constantPoolMap.clear();
      int var2 = var1.readUnsignedShort();
      this.constantPool.add(null);

      for (int var3 = 1; var3 < var2; var3++) {
         ClassFile.ConstantPoolInfo var4 = ClassFile.ConstantPoolInfo.loadConstantPoolInfo(var1);
         this.constantPool.add(var4);
         this.constantPoolMap.put(var4, (short)var3);
         if (var4.isWide()) {
            this.constantPool.add(null);
            var3++;
         }
      }
   }

   private List<ClassFile.FieldInfo> loadFields(DataInputStream var1) throws IOException {
      ArrayList var2 = new ArrayList();

      for (int var3 = var1.readUnsignedShort(); var3 > 0; var3--) {
         var2.add(new ClassFile.FieldInfo(var1.readShort(), var1.readShort(), var1.readShort(), this.loadAttributes(var1)));
      }

      return var2;
   }

   private List<ClassFile.MethodInfo> loadMethods(DataInputStream var1) throws IOException {
      int var2 = var1.readUnsignedShort();
      ArrayList var3 = new ArrayList(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         var3.add(this.loadMethodInfo(var1));
      }

      return var3;
   }

   private List<ClassFile.AttributeInfo> loadAttributes(DataInputStream var1) throws IOException {
      int var2 = var1.readUnsignedShort();
      ArrayList var3 = new ArrayList(var2);

      for (int var4 = 0; var4 < var2; var4++) {
         var3.add(this.loadAttribute(var1));
      }

      return var3;
   }

   public void store(OutputStream var1) throws IOException {
      DataOutputStream var2 = var1 instanceof DataOutputStream ? (DataOutputStream)var1 : new DataOutputStream(var1);
      var2.writeInt(-889275714);
      var2.writeShort(this.minorVersion);
      var2.writeShort(this.majorVersion);
      storeConstantPool(var2, this.constantPool);
      var2.writeShort(this.accessFlags);
      var2.writeShort(this.thisClass);
      var2.writeShort(this.superclass);
      storeShortArray(var2, this.interfaces);
      storeFields(var2, this.fieldInfos);
      storeMethods(var2, this.methodInfos);
      storeAttributes(var2, this.attributes);
   }

   private static void storeConstantPool(DataOutputStream var0, List<ClassFile.ConstantPoolInfo> var1) throws IOException {
      var0.writeShort(var1.size());

      for (int var2 = 1; var2 < var1.size(); var2++) {
         ClassFile.ConstantPoolInfo var3 = (ClassFile.ConstantPoolInfo)var1.get(var2);
         if (var3 != null) {
            var3.store(var0);
         }
      }
   }

   private static void storeShortArray(DataOutputStream var0, short[] var1) throws IOException {
      var0.writeShort(var1.length);

      for (short var5 : var1) {
         var0.writeShort(var5);
      }
   }

   private static void storeFields(DataOutputStream var0, List<ClassFile.FieldInfo> var1) throws IOException {
      var0.writeShort(var1.size());

      for (ClassFile.FieldInfo var3 : var1) {
         var3.store(var0);
      }
   }

   private static void storeMethods(DataOutputStream var0, List<ClassFile.MethodInfo> var1) throws IOException {
      var0.writeShort(var1.size());

      for (ClassFile.MethodInfo var3 : var1) {
         var3.store(var0);
      }
   }

   private static void storeAttributes(DataOutputStream var0, List<ClassFile.AttributeInfo> var1) throws IOException {
      var0.writeShort(var1.size());

      for (ClassFile.AttributeInfo var3 : var1) {
         var3.store(var0);
      }
   }

   public static String getSourceResourceName(String var0) {
      int var1 = var0.lastIndexOf(46) + 1;
      var1 = var0.indexOf(36, var1);
      if (var1 != -1) {
         var0 = var0.substring(0, var1);
      }

      return var0.replace('.', '/') + ".java";
   }

   public static String getClassFileResourceName(String var0) {
      return var0.replace('.', '/') + ".class";
   }

   public byte[] toByteArray() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();

      try {
         this.store(var1);
      } catch (IOException var3) {
         throw new ClassFile.ClassFileException(var3.toString(), var3);
      }

      return var1.toByteArray();
   }

   private ClassFile.MethodInfo loadMethodInfo(DataInputStream var1) throws IOException {
      return new ClassFile.MethodInfo(var1.readShort(), var1.readShort(), var1.readShort(), this.loadAttributes(var1));
   }

   private ClassFile.AttributeInfo loadAttribute(DataInputStream var1) throws IOException {
      short var2 = var1.readShort();
      int var3 = var1.readInt();
      final byte[] var4 = new byte[var3];
      var1.readFully(var4);
      ByteArrayInputStream var5 = new ByteArrayInputStream(var4);
      DataInputStream var6 = new DataInputStream(var5);
      String var7 = this.getConstantUtf8(var2);
      ClassFile.AttributeInfo var8;
      if ("ConstantValue".equals(var7)) {
         var8 = ClassFile.ConstantValueAttribute.loadBody(var2, var6);
      } else if ("Code".equals(var7)) {
         var8 = ClassFile.CodeAttribute.loadBody(var2, this, var6);
      } else if ("Exceptions".equals(var7)) {
         var8 = ClassFile.ExceptionsAttribute.loadBody(var2, var6);
      } else if ("InnerClasses".equals(var7)) {
         var8 = ClassFile.InnerClassesAttribute.loadBody(var2, var6);
      } else if ("Synthetic".equals(var7)) {
         var8 = ClassFile.SyntheticAttribute.loadBody(var2, var6);
      } else if ("Signature".equals(var7)) {
         var8 = ClassFile.SignatureAttribute.loadBody(var2, var6);
      } else if ("SourceFile".equals(var7)) {
         var8 = ClassFile.SourceFileAttribute.loadBody(var2, var6);
      } else if ("StackMapTable".equals(var7)) {
         var8 = ClassFile.StackMapTableAttribute.loadBody(var2, var6, this);
      } else if ("LineNumberTable".equals(var7)) {
         var8 = ClassFile.LineNumberTableAttribute.loadBody(var2, var6);
      } else if ("LocalVariableTable".equals(var7)) {
         var8 = ClassFile.LocalVariableTableAttribute.loadBody(var2, var6);
      } else if ("Deprecated".equals(var7)) {
         var8 = ClassFile.DeprecatedAttribute.loadBody(var2, var6);
      } else if ("AnnotationDefault".equals(var7)) {
         var8 = ClassFile.AnnotationDefaultAttribute.loadBody(var2, var6);
      } else if ("RuntimeVisibleAnnotations".equals(var7)) {
         var8 = ClassFile.AnnotationsAttribute.loadBody(var2, var6);
      } else {
         if (!"RuntimeInvisibleAnnotations".equals(var7)) {
            return new ClassFile.AttributeInfo(var2) {
               @Override
               protected void storeBody(DataOutputStream var1) throws IOException {
                  var1.write(var4);
               }
            };
         }

         var8 = ClassFile.AnnotationsAttribute.loadBody(var2, var6);
      }

      if (var5.available() > 0) {
         throw new ClassFile.ClassFileException(var4.length - var5.available() + " bytes of trailing garbage in body of attribute \"" + var7 + "\"");
      } else {
         return var8;
      }
   }

   private static ClassFile.ElementValue loadElementValue(DataInputStream var0) throws IOException {
      byte var1 = var0.readByte();
      switch (var1) {
         case 64:
            return ClassFile.AnnotationsAttribute.loadAnnotation(var0);
         case 65:
         case 69:
         case 71:
         case 72:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 100:
         case 102:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 110:
         case 111:
         case 112:
         case 113:
         case 114:
         default:
            throw new ClassFile.ClassFileException("Invalid element-value-pair tag '" + (char)var1 + "'");
         case 66:
            return new ClassFile.ByteElementValue(var0.readShort());
         case 67:
            return new ClassFile.CharElementValue(var0.readShort());
         case 68:
            return new ClassFile.DoubleElementValue(var0.readShort());
         case 70:
            return new ClassFile.FloatElementValue(var0.readShort());
         case 73:
            return new ClassFile.IntElementValue(var0.readShort());
         case 74:
            return new ClassFile.LongElementValue(var0.readShort());
         case 83:
            return new ClassFile.ShortElementValue(var0.readShort());
         case 90:
            return new ClassFile.BooleanElementValue(var0.readShort());
         case 91:
            ClassFile.ElementValue[] var2 = new ClassFile.ElementValue[var0.readUnsignedShort()];

            for (int var3 = 0; var3 < var2.length; var3++) {
               var2[var3] = loadElementValue(var0);
            }

            return new ClassFile.ArrayElementValue(var2);
         case 99:
            return new ClassFile.ClassElementValue(var0.readShort());
         case 101:
            return new ClassFile.EnumConstValue(var0.readShort(), var0.readShort());
         case 115:
            return new ClassFile.StringElementValue(var0.readShort());
      }
   }

   public ClassFile.StackMapTableAttribute.ObjectVariableInfo newObjectVariableInfo(String var1) {
      return new ClassFile.StackMapTableAttribute.ObjectVariableInfo(this.addConstantClassInfo(var1), var1);
   }

   public ClassFile.StackMapTableAttribute.UninitializedVariableInfo newUninitializedVariableInfo(short var1) {
      return new ClassFile.StackMapTableAttribute.UninitializedVariableInfo(var1);
   }

   @Override
   public String toString() {
      try {
         return this.getConstantUtf8(this.getConstantClassInfo(this.thisClass).nameIndex);
      } catch (Exception var2) {
         return super.toString();
      }
   }

   public static class Annotation implements ClassFile.ElementValue {
      public final short typeIndex;
      public final Map<Short, ClassFile.ElementValue> elementValuePairs;

      public Annotation(short var1, Map<Short, ClassFile.ElementValue> var2) {
         this.typeIndex = var1;
         this.elementValuePairs = var2;
      }

      @Override
      public byte getTag() {
         return 64;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeShort(this.typeIndex);
         var1.writeShort(this.elementValuePairs.size());

         for (java.util.Map.Entry var3 : this.elementValuePairs.entrySet()) {
            Short var4 = (Short)var3.getKey();
            ClassFile.ElementValue var5 = (ClassFile.ElementValue)var3.getValue();
            var1.writeShort(var4);
            var1.writeByte(var5.getTag());
            var5.store(var1);
         }
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(ClassFile.ElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitAnnotation(this);
      }
   }

   public static class AnnotationDefaultAttribute extends ClassFile.AttributeInfo {
      private final ClassFile.ElementValue elementValue;

      public AnnotationDefaultAttribute(short var1, ClassFile.ElementValue var2) {
         super(var1);
         this.elementValue = var2;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         return new ClassFile.AnnotationDefaultAttribute(var0, ClassFile.loadElementValue(var1));
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeByte(this.elementValue.getTag());
         this.elementValue.store(var1);
      }
   }

   public static class AnnotationsAttribute extends ClassFile.AttributeInfo {
      private final List<ClassFile.Annotation> annotations;

      AnnotationsAttribute(short var1) {
         super(var1);
         this.annotations = new ArrayList<>();
      }

      AnnotationsAttribute(short var1, ClassFile.Annotation[] var2) {
         super(var1);
         this.annotations = new ArrayList<>(Arrays.asList(var2));
      }

      public List<ClassFile.Annotation> getAnnotations() {
         return this.annotations;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         ClassFile.Annotation[] var2 = new ClassFile.Annotation[var1.readUnsignedShort()];

         for (short var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = loadAnnotation(var1);
         }

         return new ClassFile.AnnotationsAttribute(var0, var2);
      }

      private static ClassFile.Annotation loadAnnotation(DataInputStream var0) throws IOException {
         return new ClassFile.Annotation(var0.readShort(), loadElementValuePairs(var0));
      }

      private static Map<Short, ClassFile.ElementValue> loadElementValuePairs(DataInputStream var0) throws IOException {
         int var1 = var0.readUnsignedShort();
         if (var1 == 0) {
            return Collections.emptyMap();
         }

         HashMap var2 = new HashMap();

         for (int var3 = 0; var3 < var1; var3++) {
            var2.put(var0.readShort(), ClassFile.loadElementValue(var0));
         }

         return var2;
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.annotations.size());

         for (ClassFile.Annotation var3 : this.annotations) {
            var3.store(var1);
         }
      }
   }

   public static final class ArrayElementValue implements ClassFile.ElementValue {
      public final ClassFile.ElementValue[] values;

      public ArrayElementValue(ClassFile.ElementValue[] var1) {
         this.values = var1;
      }

      @Override
      public byte getTag() {
         return 91;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeShort(this.values.length);

         for (ClassFile.ElementValue var5 : this.values) {
            var1.writeByte(var5.getTag());
            var5.store(var1);
         }
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(ClassFile.ElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitArrayElementValue(this);
      }
   }

   public abstract static class AttributeInfo {
      private final short nameIndex;

      public AttributeInfo(short var1) {
         this.nameIndex = var1;
      }

      public void store(DataOutputStream var1) throws IOException {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         this.storeBody(new DataOutputStream(var2));
         var1.writeShort(this.nameIndex);
         var1.writeInt(var2.size());
         var2.writeTo(var1);
      }

      protected abstract void storeBody(DataOutputStream var1) throws IOException;
   }

   public static final class BooleanElementValue extends ClassFile.ConstantElementValue {
      public BooleanElementValue(short var1) {
         super((byte)90, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitBooleanElementValue(this);
      }
   }

   public static final class ByteElementValue extends ClassFile.ConstantElementValue {
      public ByteElementValue(short var1) {
         super((byte)66, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitByteElementValue(this);
      }
   }

   public static final class CharElementValue extends ClassFile.ConstantElementValue {
      public CharElementValue(short var1) {
         super((byte)67, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitCharElementValue(this);
      }
   }

   public static final class ClassElementValue extends ClassFile.ConstantElementValue {
      public ClassElementValue(short var1) {
         super((byte)99, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitClassElementValue(this);
      }
   }

   public static class ClassFileException extends RuntimeException {
      public ClassFileException(String var1) {
         super(var1);
      }

      public ClassFileException(String var1, Throwable var2) {
         super(var1, var2);
      }
   }

   public static class CodeAttribute extends ClassFile.AttributeInfo {
      private final short maxStack;
      private final short maxLocals;
      public final byte[] code;
      private final ClassFile.CodeAttribute.ExceptionTableEntry[] exceptionTableEntries;
      private final ClassFile.AttributeInfo[] attributes;

      public CodeAttribute(short var1, short var2, short var3, byte[] var4, ClassFile.CodeAttribute.ExceptionTableEntry[] var5, ClassFile.AttributeInfo[] var6) {
         super(var1);
         this.maxStack = var2;
         this.maxLocals = var3;
         this.code = var4;
         this.exceptionTableEntries = var5;
         this.attributes = var6;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, ClassFile var1, DataInputStream var2) throws IOException {
         short var3 = var2.readShort();
         short var4 = var2.readShort();
         byte[] var5 = ClassFile.readLengthAndBytes(var2);
         ClassFile.CodeAttribute.ExceptionTableEntry[] var6 = new ClassFile.CodeAttribute.ExceptionTableEntry[var2.readUnsignedShort()];

         for (int var7 = 0; var7 < var6.length; var7++) {
            var6[var7] = new ClassFile.CodeAttribute.ExceptionTableEntry(var2.readShort(), var2.readShort(), var2.readShort(), var2.readShort());
         }

         ClassFile.AttributeInfo[] var9 = new ClassFile.AttributeInfo[var2.readUnsignedShort()];

         for (int var8 = 0; var8 < var9.length; var8++) {
            var9[var8] = var1.loadAttribute(var2);
         }

         return new ClassFile.CodeAttribute(var0, var3, var4, var5, var6, var9);
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.maxStack);
         var1.writeShort(this.maxLocals);
         var1.writeInt(this.code.length);
         var1.write(this.code);
         var1.writeShort(this.exceptionTableEntries.length);

         for (ClassFile.CodeAttribute.ExceptionTableEntry var5 : this.exceptionTableEntries) {
            var1.writeShort(var5.startPc);
            var1.writeShort(var5.endPc);
            var1.writeShort(var5.handlerPc);
            var1.writeShort(var5.catchType);
         }

         var1.writeShort(this.attributes.length);

         for (ClassFile.AttributeInfo var9 : this.attributes) {
            var9.store(var1);
         }
      }

      public static class ExceptionTableEntry {
         final short startPc;
         final short endPc;
         final short handlerPc;
         final short catchType;

         public ExceptionTableEntry(short var1, short var2, short var3, short var4) {
            this.startPc = var1;
            this.endPc = var2;
            this.handlerPc = var3;
            this.catchType = var4;
         }
      }
   }

   public static class ConstantClassInfo extends ClassFile.ConstantPoolInfo {
      private final short nameIndex;

      public ConstantClassInfo(short var1) {
         this.nameIndex = var1;
      }

      public String getName(ClassFile var1) {
         return var1.getConstantUtf8(this.nameIndex);
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(7);
         var1.writeShort(this.nameIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_Class_info(" + this.nameIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantClassInfo && ((ClassFile.ConstantClassInfo)var1).nameIndex == this.nameIndex;
      }

      @Override
      public int hashCode() {
         return this.nameIndex;
      }
   }

   private static class ConstantDoubleInfo extends ClassFile.ConstantValuePoolInfo {
      private final double value;

      ConstantDoubleInfo(double var1) {
         this.value = var1;
      }

      @Override
      public Object getValue(ClassFile var1) {
         return this.value;
      }

      @Override
      public boolean isWide() {
         return true;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(6);
         var1.writeDouble(this.value);
      }

      @Override
      public String toString() {
         return "CONSTANT_Double_info(" + this.value + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantDoubleInfo && ((ClassFile.ConstantDoubleInfo)var1).value == this.value;
      }

      @Override
      public int hashCode() {
         long var1 = Double.doubleToLongBits(this.value);
         return (int)var1 ^ (int)(var1 >> 32);
      }
   }

   public abstract static class ConstantElementValue implements ClassFile.ElementValue {
      private final byte tag;
      public final short constantValueIndex;

      public ConstantElementValue(byte var1, short var2) {
         this.tag = var1;
         this.constantValueIndex = var2;
      }

      @Override
      public byte getTag() {
         return this.tag;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeShort(this.constantValueIndex);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(ClassFile.ElementValue.Visitor<R, EX> var1) throws EX {
         return this.accept((ClassFile.ConstantElementValue.Visitor<R, EX>)var1);
      }

      @Nullable
      protected abstract <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX;

      public interface Visitor<R, EX extends Throwable> {
         R visitBooleanElementValue(ClassFile.BooleanElementValue var1) throws EX;

         R visitByteElementValue(ClassFile.ByteElementValue var1) throws EX;

         R visitCharElementValue(ClassFile.CharElementValue var1) throws EX;

         R visitClassElementValue(ClassFile.ClassElementValue var1) throws EX;

         R visitDoubleElementValue(ClassFile.DoubleElementValue var1) throws EX;

         R visitFloatElementValue(ClassFile.FloatElementValue var1) throws EX;

         R visitIntElementValue(ClassFile.IntElementValue var1) throws EX;

         R visitLongElementValue(ClassFile.LongElementValue var1) throws EX;

         R visitShortElementValue(ClassFile.ShortElementValue var1) throws EX;

         R visitStringElementValue(ClassFile.StringElementValue var1) throws EX;
      }
   }

   public static class ConstantFieldrefInfo extends ClassFile.ConstantPoolInfo {
      private final short classIndex;
      private final short nameAndTypeIndex;

      public ConstantFieldrefInfo(short var1, short var2) {
         this.classIndex = var1;
         this.nameAndTypeIndex = var2;
      }

      public ClassFile.ConstantClassInfo getClassInfo(ClassFile var1) {
         return var1.getConstantClassInfo(this.classIndex);
      }

      public ClassFile.ConstantNameAndTypeInfo getNameAndType(ClassFile var1) {
         return var1.getConstantNameAndTypeInfo(this.nameAndTypeIndex);
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(9);
         var1.writeShort(this.classIndex);
         var1.writeShort(this.nameAndTypeIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_Fieldref_info(" + this.classIndex + ", " + this.nameAndTypeIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantFieldrefInfo
            && ((ClassFile.ConstantFieldrefInfo)var1).classIndex == this.classIndex
            && ((ClassFile.ConstantFieldrefInfo)var1).nameAndTypeIndex == this.nameAndTypeIndex;
      }

      @Override
      public int hashCode() {
         return this.classIndex + (this.nameAndTypeIndex << 16);
      }
   }

   private static class ConstantFloatInfo extends ClassFile.ConstantValuePoolInfo {
      private final float value;

      ConstantFloatInfo(float var1) {
         this.value = var1;
      }

      @Override
      public Object getValue(ClassFile var1) {
         return this.value;
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(4);
         var1.writeFloat(this.value);
      }

      @Override
      public String toString() {
         return "CONSTANT_Float_info(" + this.value + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantFloatInfo && ((ClassFile.ConstantFloatInfo)var1).value == this.value;
      }

      @Override
      public int hashCode() {
         return Float.floatToIntBits(this.value);
      }
   }

   private static class ConstantIntegerInfo extends ClassFile.ConstantValuePoolInfo {
      private final int value;

      ConstantIntegerInfo(int var1) {
         this.value = var1;
      }

      @Override
      public Object getValue(ClassFile var1) {
         return this.value;
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(3);
         var1.writeInt(this.value);
      }

      @Override
      public String toString() {
         return "CONSTANT_Integer_info(" + this.value + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantIntegerInfo && ((ClassFile.ConstantIntegerInfo)var1).value == this.value;
      }

      @Override
      public int hashCode() {
         return this.value;
      }
   }

   public static class ConstantInterfaceMethodrefInfo extends ClassFile.ConstantPoolInfo {
      private final short classIndex;
      private final short nameAndTypeIndex;

      public ConstantInterfaceMethodrefInfo(short var1, short var2) {
         this.classIndex = var1;
         this.nameAndTypeIndex = var2;
      }

      public ClassFile.ConstantClassInfo getClassInfo(ClassFile var1) {
         return var1.getConstantClassInfo(this.classIndex);
      }

      public ClassFile.ConstantNameAndTypeInfo getNameAndType(ClassFile var1) {
         return var1.getConstantNameAndTypeInfo(this.nameAndTypeIndex);
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(11);
         var1.writeShort(this.classIndex);
         var1.writeShort(this.nameAndTypeIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_InterfaceMethodref_info(" + this.classIndex + ", " + this.nameAndTypeIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantInterfaceMethodrefInfo
            && ((ClassFile.ConstantInterfaceMethodrefInfo)var1).classIndex == this.classIndex
            && ((ClassFile.ConstantInterfaceMethodrefInfo)var1).nameAndTypeIndex == this.nameAndTypeIndex;
      }

      @Override
      public int hashCode() {
         return this.classIndex + (this.nameAndTypeIndex << 16);
      }
   }

   public static class ConstantInvokeDynamicInfo extends ClassFile.ConstantPoolInfo {
      private final short bootstrapMethodAttrIndex;
      private final short nameAndTypeIndex;

      public ConstantInvokeDynamicInfo(short var1, short var2) {
         this.bootstrapMethodAttrIndex = var1;
         this.nameAndTypeIndex = var2;
      }

      public short getBootstrapMethodAttrIndex() {
         return this.bootstrapMethodAttrIndex;
      }

      public short getNameAndTypeIndex() {
         return this.nameAndTypeIndex;
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(18);
         var1.writeShort(this.bootstrapMethodAttrIndex);
         var1.writeShort(this.nameAndTypeIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_InvokeDynamic_info(" + this.bootstrapMethodAttrIndex + ", " + this.nameAndTypeIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantInvokeDynamicInfo
            && ((ClassFile.ConstantInvokeDynamicInfo)var1).bootstrapMethodAttrIndex == this.bootstrapMethodAttrIndex
            && ((ClassFile.ConstantInvokeDynamicInfo)var1).nameAndTypeIndex == this.nameAndTypeIndex;
      }

      @Override
      public int hashCode() {
         return this.bootstrapMethodAttrIndex + (this.nameAndTypeIndex << 16);
      }
   }

   private static class ConstantLongInfo extends ClassFile.ConstantValuePoolInfo {
      private final long value;

      ConstantLongInfo(long var1) {
         this.value = var1;
      }

      @Override
      public Object getValue(ClassFile var1) {
         return this.value;
      }

      @Override
      public boolean isWide() {
         return true;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(5);
         var1.writeLong(this.value);
      }

      @Override
      public String toString() {
         return "CONSTANT_Long_info(" + this.value + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantLongInfo && ((ClassFile.ConstantLongInfo)var1).value == this.value;
      }

      @Override
      public int hashCode() {
         return (int)this.value ^ (int)(this.value >> 32);
      }
   }

   public static class ConstantMethodHandleInfo extends ClassFile.ConstantPoolInfo {
      private final byte referenceKind;
      private final short referenceIndex;

      public ConstantMethodHandleInfo(byte var1, short var2) {
         this.referenceKind = var1;
         this.referenceIndex = var2;
      }

      public byte getReferenceKind() {
         return this.referenceKind;
      }

      public short getReferenceIndex() {
         return this.referenceIndex;
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(15);
         var1.writeByte(this.referenceKind);
         var1.writeShort(this.referenceIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_MethodHandle_info(" + this.referenceKind + ", " + this.referenceIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantMethodHandleInfo
            && ((ClassFile.ConstantMethodHandleInfo)var1).referenceKind == this.referenceKind
            && ((ClassFile.ConstantMethodHandleInfo)var1).referenceIndex == this.referenceIndex;
      }

      @Override
      public int hashCode() {
         return this.referenceKind + (this.referenceIndex << 16);
      }
   }

   public static class ConstantMethodTypeInfo extends ClassFile.ConstantPoolInfo {
      private final short descriptorIndex;

      public ConstantMethodTypeInfo(short var1) {
         this.descriptorIndex = var1;
      }

      public short getDescriptorIndex() {
         return this.descriptorIndex;
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(16);
         var1.writeShort(this.descriptorIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_MethodType_info(" + this.descriptorIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantMethodTypeInfo && ((ClassFile.ConstantMethodTypeInfo)var1).descriptorIndex == this.descriptorIndex;
      }

      @Override
      public int hashCode() {
         return this.descriptorIndex;
      }
   }

   public static class ConstantMethodrefInfo extends ClassFile.ConstantPoolInfo {
      private final short classIndex;
      private final short nameAndTypeIndex;

      public ConstantMethodrefInfo(short var1, short var2) {
         this.classIndex = var1;
         this.nameAndTypeIndex = var2;
      }

      public ClassFile.ConstantClassInfo getClassInfo(ClassFile var1) {
         return var1.getConstantClassInfo(this.classIndex);
      }

      public ClassFile.ConstantNameAndTypeInfo getNameAndType(ClassFile var1) {
         return var1.getConstantNameAndTypeInfo(this.nameAndTypeIndex);
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(10);
         var1.writeShort(this.classIndex);
         var1.writeShort(this.nameAndTypeIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_Methodref_info(" + this.classIndex + ", " + this.nameAndTypeIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantMethodrefInfo
            && ((ClassFile.ConstantMethodrefInfo)var1).classIndex == this.classIndex
            && ((ClassFile.ConstantMethodrefInfo)var1).nameAndTypeIndex == this.nameAndTypeIndex;
      }

      @Override
      public int hashCode() {
         return this.classIndex + (this.nameAndTypeIndex << 16);
      }
   }

   public static class ConstantNameAndTypeInfo extends ClassFile.ConstantPoolInfo {
      private final short nameIndex;
      private final short descriptorIndex;

      public ConstantNameAndTypeInfo(short var1, short var2) {
         this.nameIndex = var1;
         this.descriptorIndex = var2;
      }

      public String getName(ClassFile var1) {
         return var1.getConstantUtf8(this.nameIndex);
      }

      public String getDescriptor(ClassFile var1) {
         return var1.getConstantUtf8(this.descriptorIndex);
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(12);
         var1.writeShort(this.nameIndex);
         var1.writeShort(this.descriptorIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_NameAndType_info(" + this.nameIndex + ", " + this.descriptorIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantNameAndTypeInfo
            && ((ClassFile.ConstantNameAndTypeInfo)var1).nameIndex == this.nameIndex
            && ((ClassFile.ConstantNameAndTypeInfo)var1).descriptorIndex == this.descriptorIndex;
      }

      @Override
      public int hashCode() {
         return this.nameIndex + (this.descriptorIndex << 16);
      }
   }

   public abstract static class ConstantPoolInfo {
      protected abstract void store(DataOutputStream var1) throws IOException;

      public abstract boolean isWide();

      private static ClassFile.ConstantPoolInfo loadConstantPoolInfo(DataInputStream var0) throws IOException {
         byte var1 = var0.readByte();
         switch (var1) {
            case 1:
               return new ClassFile.ConstantUtf8Info(var0.readUTF());
            case 2:
            case 13:
            case 14:
            case 17:
            default:
               throw new ClassFile.ClassFileException("Invalid constant pool tag " + var1);
            case 3:
               return new ClassFile.ConstantIntegerInfo(var0.readInt());
            case 4:
               return new ClassFile.ConstantFloatInfo(var0.readFloat());
            case 5:
               return new ClassFile.ConstantLongInfo(var0.readLong());
            case 6:
               return new ClassFile.ConstantDoubleInfo(var0.readDouble());
            case 7:
               return new ClassFile.ConstantClassInfo(var0.readShort());
            case 8:
               return new ClassFile.ConstantStringInfo(var0.readShort());
            case 9:
               return new ClassFile.ConstantFieldrefInfo(var0.readShort(), var0.readShort());
            case 10:
               return new ClassFile.ConstantMethodrefInfo(var0.readShort(), var0.readShort());
            case 11:
               return new ClassFile.ConstantInterfaceMethodrefInfo(var0.readShort(), var0.readShort());
            case 12:
               return new ClassFile.ConstantNameAndTypeInfo(var0.readShort(), var0.readShort());
            case 15:
               return new ClassFile.ConstantMethodHandleInfo(var0.readByte(), var0.readShort());
            case 16:
               return new ClassFile.ConstantMethodTypeInfo(var0.readShort());
            case 18:
               return new ClassFile.ConstantInvokeDynamicInfo(var0.readShort(), var0.readShort());
         }
      }
   }

   static class ConstantStringInfo extends ClassFile.ConstantValuePoolInfo {
      private final short stringIndex;

      ConstantStringInfo(short var1) {
         this.stringIndex = var1;
      }

      @Override
      public Object getValue(ClassFile var1) {
         return var1.getConstantUtf8(this.stringIndex);
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(8);
         var1.writeShort(this.stringIndex);
      }

      @Override
      public String toString() {
         return "CONSTANT_String_info(" + this.stringIndex + ")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantStringInfo && ((ClassFile.ConstantStringInfo)var1).stringIndex == this.stringIndex;
      }

      @Override
      public int hashCode() {
         return this.stringIndex;
      }
   }

   public static class ConstantUtf8Info extends ClassFile.ConstantValuePoolInfo {
      private final String s;

      public ConstantUtf8Info(String var1) {
         assert var1 != null;
         this.s = var1;
      }

      @Override
      public Object getValue(ClassFile var1) {
         return this.s;
      }

      public String getString() {
         return this.s;
      }

      @Override
      public boolean isWide() {
         return false;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeByte(1);

         try {
            var1.writeUTF(this.s);
         } catch (UTFDataFormatException var3) {
            throw new ClassFile.ClassFileException("String constant too long to store in class file");
         }
      }

      @Override
      public String toString() {
         return "CONSTANT_Utf8_info(\"" + this.s + "\")";
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         return var1 instanceof ClassFile.ConstantUtf8Info && ((ClassFile.ConstantUtf8Info)var1).s.equals(this.s);
      }

      @Override
      public int hashCode() {
         return this.s.hashCode();
      }
   }

   public static class ConstantValueAttribute extends ClassFile.AttributeInfo {
      private final short constantValueIndex;

      ConstantValueAttribute(short var1, short var2) {
         super(var1);
         this.constantValueIndex = var2;
      }

      public ClassFile.ConstantValuePoolInfo getConstantValue(ClassFile var1) {
         return var1.getConstantValuePoolInfo(this.constantValueIndex);
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         return new ClassFile.ConstantValueAttribute(var0, var1.readShort());
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.constantValueIndex);
      }
   }

   public abstract static class ConstantValuePoolInfo extends ClassFile.ConstantPoolInfo {
      public abstract Object getValue(ClassFile var1);
   }

   public static class DeprecatedAttribute extends ClassFile.AttributeInfo {
      public DeprecatedAttribute(short var1) {
         super(var1);
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) {
         return new ClassFile.DeprecatedAttribute(var0);
      }

      @Override
      protected void storeBody(DataOutputStream var1) {
      }
   }

   public static final class DoubleElementValue extends ClassFile.ConstantElementValue {
      public DoubleElementValue(short var1) {
         super((byte)68, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitDoubleElementValue(this);
      }
   }

   public interface ElementValue {
      byte getTag();

      void store(DataOutputStream var1) throws IOException;

      @Nullable
      <R, EX extends Throwable> R accept(ClassFile.ElementValue.Visitor<R, EX> var1) throws EX;

      interface Visitor<R, EX extends Throwable> extends ClassFile.ConstantElementValue.Visitor<R, EX> {
         R visitAnnotation(ClassFile.Annotation var1) throws EX;

         R visitArrayElementValue(ClassFile.ArrayElementValue var1) throws EX;

         R visitEnumConstValue(ClassFile.EnumConstValue var1) throws EX;
      }
   }

   public static final class EnumConstValue implements ClassFile.ElementValue {
      public final short typeNameIndex;
      public final short constNameIndex;

      public EnumConstValue(short var1, short var2) {
         this.typeNameIndex = var1;
         this.constNameIndex = var2;
      }

      @Override
      public byte getTag() {
         return 101;
      }

      @Override
      public void store(DataOutputStream var1) throws IOException {
         var1.writeShort(this.typeNameIndex);
         var1.writeShort(this.constNameIndex);
      }

      @Nullable
      @Override
      public <R, EX extends Throwable> R accept(ClassFile.ElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitEnumConstValue(this);
      }
   }

   public static class ExceptionsAttribute extends ClassFile.AttributeInfo {
      private final short[] exceptionIndexes;

      public ExceptionsAttribute(short var1, short[] var2) {
         super(var1);
         this.exceptionIndexes = var2;
      }

      public ClassFile.ConstantClassInfo[] getExceptions(ClassFile var1) {
         ClassFile.ConstantClassInfo[] var2 = new ClassFile.ConstantClassInfo[this.exceptionIndexes.length];

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = var1.getConstantClassInfo(this.exceptionIndexes[var3]);
         }

         return var2;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         return new ClassFile.ExceptionsAttribute(var0, ClassFile.readShortArray(var1));
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         ClassFile.storeShortArray(var1, this.exceptionIndexes);
      }
   }

   public class FieldInfo implements Annotatable {
      private final short accessFlags;
      private final short nameIndex;
      private final short descriptorIndex;
      private final List<ClassFile.AttributeInfo> attributes;

      public FieldInfo(short var2, short var3, short var4, List<ClassFile.AttributeInfo> var5) {
         this.accessFlags = var2;
         this.nameIndex = var3;
         this.descriptorIndex = var4;
         this.attributes = var5;
      }

      public short getAccessFlags() {
         return this.accessFlags;
      }

      @Override
      public ClassFile.Annotation[] getAnnotations(boolean var1) {
         ClassFile.AnnotationsAttribute var2 = ClassFile.this.getAnnotationsAttribute(var1, this.attributes);
         return var2 == null ? new ClassFile.Annotation[0] : var2.annotations.toArray(new ClassFile.Annotation[var2.annotations.size()]);
      }

      public String getName(ClassFile var1) {
         return var1.getConstantUtf8(this.nameIndex);
      }

      public String getDescriptor(ClassFile var1) {
         return var1.getConstantUtf8(this.descriptorIndex);
      }

      public ClassFile.AttributeInfo[] getAttributes() {
         return this.attributes.toArray(new ClassFile.AttributeInfo[this.attributes.size()]);
      }

      public void addAttribute(ClassFile.AttributeInfo var1) {
         this.attributes.add(var1);
      }

      @Override
      public void addAnnotationsAttributeEntry(boolean var1, String var2, Map<Short, ClassFile.ElementValue> var3) {
         ClassFile.this.addAnnotationsAttributeEntry(var1, var2, var3, this.attributes);
      }

      public void store(DataOutputStream var1) throws IOException {
         var1.writeShort(this.accessFlags);
         var1.writeShort(this.nameIndex);
         var1.writeShort(this.descriptorIndex);
         ClassFile.storeAttributes(var1, this.attributes);
      }
   }

   public static final class FloatElementValue extends ClassFile.ConstantElementValue {
      public FloatElementValue(short var1) {
         super((byte)70, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitFloatElementValue(this);
      }
   }

   public static class InnerClassesAttribute extends ClassFile.AttributeInfo {
      private final List<ClassFile.InnerClassesAttribute.Entry> entries;

      InnerClassesAttribute(short var1) {
         super(var1);
         this.entries = new ArrayList<>();
      }

      InnerClassesAttribute(short var1, ClassFile.InnerClassesAttribute.Entry[] var2) {
         super(var1);
         this.entries = new ArrayList<>(Arrays.asList(var2));
      }

      public List<ClassFile.InnerClassesAttribute.Entry> getEntries() {
         return this.entries;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         ClassFile.InnerClassesAttribute.Entry[] var2 = new ClassFile.InnerClassesAttribute.Entry[var1.readUnsignedShort()];

         for (short var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = new ClassFile.InnerClassesAttribute.Entry(var1.readShort(), var1.readShort(), var1.readShort(), var1.readShort());
         }

         return new ClassFile.InnerClassesAttribute(var0, var2);
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.entries.size());

         for (ClassFile.InnerClassesAttribute.Entry var3 : this.entries) {
            var1.writeShort(var3.innerClassInfoIndex);
            var1.writeShort(var3.outerClassInfoIndex);
            var1.writeShort(var3.innerNameIndex);
            var1.writeShort(var3.innerClassAccessFlags);
         }
      }

      public static class Entry {
         public final short innerClassInfoIndex;
         public final short outerClassInfoIndex;
         public final short innerNameIndex;
         public final short innerClassAccessFlags;

         public Entry(short var1, short var2, short var3, short var4) {
            this.innerClassInfoIndex = var1;
            this.outerClassInfoIndex = var2;
            this.innerNameIndex = var3;
            this.innerClassAccessFlags = var4;
         }
      }
   }

   public static final class IntElementValue extends ClassFile.ConstantElementValue {
      public IntElementValue(short var1) {
         super((byte)73, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitIntElementValue(this);
      }
   }

   public static class LineNumberTableAttribute extends ClassFile.AttributeInfo {
      private final ClassFile.LineNumberTableAttribute.Entry[] entries;

      public LineNumberTableAttribute(short var1, ClassFile.LineNumberTableAttribute.Entry[] var2) {
         super(var1);
         this.entries = var2;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         ClassFile.LineNumberTableAttribute.Entry[] var2 = new ClassFile.LineNumberTableAttribute.Entry[var1.readUnsignedShort()];

         for (short var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = new ClassFile.LineNumberTableAttribute.Entry(var1.readShort(), var1.readShort());
         }

         return new ClassFile.LineNumberTableAttribute(var0, var2);
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.entries.length);

         for (ClassFile.LineNumberTableAttribute.Entry var5 : this.entries) {
            var1.writeShort(var5.startPc);
            var1.writeShort(var5.lineNumber);
         }
      }

      public static class Entry {
         public final short startPc;
         public final short lineNumber;

         public Entry(short var1, short var2) {
            this.startPc = var1;
            this.lineNumber = var2;
         }
      }
   }

   public static class LocalVariableTableAttribute extends ClassFile.AttributeInfo {
      private final ClassFile.LocalVariableTableAttribute.Entry[] entries;

      public LocalVariableTableAttribute(short var1, ClassFile.LocalVariableTableAttribute.Entry[] var2) {
         super(var1);
         this.entries = var2;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         ClassFile.LocalVariableTableAttribute.Entry[] var2 = new ClassFile.LocalVariableTableAttribute.Entry[var1.readUnsignedShort()];

         for (short var3 = 0; var3 < var2.length; var3++) {
            var2[var3] = new ClassFile.LocalVariableTableAttribute.Entry(
               var1.readShort(), var1.readShort(), var1.readShort(), var1.readShort(), var1.readShort()
            );
         }

         return new ClassFile.LocalVariableTableAttribute(var0, var2);
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.entries.length);

         for (ClassFile.LocalVariableTableAttribute.Entry var5 : this.entries) {
            var1.writeShort(var5.startPc);
            var1.writeShort(var5.length);
            var1.writeShort(var5.nameIndex);
            var1.writeShort(var5.descriptorIndex);
            var1.writeShort(var5.index);
         }
      }

      public static class Entry {
         public final short startPc;
         public final short length;
         public final short nameIndex;
         public final short descriptorIndex;
         public final short index;

         public Entry(short var1, short var2, short var3, short var4, short var5) {
            this.startPc = var1;
            this.length = var2;
            this.nameIndex = var3;
            this.descriptorIndex = var4;
            this.index = var5;
         }
      }
   }

   public static final class LongElementValue extends ClassFile.ConstantElementValue {
      public LongElementValue(short var1) {
         super((byte)74, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitLongElementValue(this);
      }
   }

   public class MethodInfo implements Annotatable {
      private final short accessFlags;
      private final short nameIndex;
      private final short descriptorIndex;
      private final List<ClassFile.AttributeInfo> attributes;

      public MethodInfo(short var2, short var3, short var4, List<ClassFile.AttributeInfo> var5) {
         this.accessFlags = var2;
         this.nameIndex = var3;
         this.descriptorIndex = var4;
         this.attributes = var5;
      }

      public ClassFile getClassFile() {
         return ClassFile.this;
      }

      public short getAccessFlags() {
         return this.accessFlags;
      }

      @Override
      public ClassFile.Annotation[] getAnnotations(boolean var1) {
         ClassFile.AnnotationsAttribute var2 = ClassFile.this.getAnnotationsAttribute(var1, this.attributes);
         return var2 == null ? new ClassFile.Annotation[0] : var2.annotations.toArray(new ClassFile.Annotation[var2.annotations.size()]);
      }

      public String getName() {
         return ClassFile.this.getConstantUtf8(this.nameIndex);
      }

      public String getDescriptor() {
         return ClassFile.this.getConstantUtf8(this.descriptorIndex);
      }

      public ClassFile.AttributeInfo[] getAttributes() {
         return this.attributes.toArray(new ClassFile.AttributeInfo[this.attributes.size()]);
      }

      public void addAttribute(ClassFile.AttributeInfo var1) {
         this.attributes.add(var1);
      }

      @Override
      public void addAnnotationsAttributeEntry(boolean var1, String var2, Map<Short, ClassFile.ElementValue> var3) {
         ClassFile.this.addAnnotationsAttributeEntry(var1, var2, var3, this.attributes);
      }

      public void store(DataOutputStream var1) throws IOException {
         var1.writeShort(this.accessFlags);
         var1.writeShort(this.nameIndex);
         var1.writeShort(this.descriptorIndex);
         ClassFile.storeAttributes(var1, this.attributes);
      }

      @Override
      public String toString() {
         try {
            return ClassFile.this + "." + ClassFile.this.getConstantUtf8(this.nameIndex) + "(...)";
         } catch (Exception var2) {
            return super.toString();
         }
      }
   }

   public static final class ShortElementValue extends ClassFile.ConstantElementValue {
      public ShortElementValue(short var1) {
         super((byte)83, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitShortElementValue(this);
      }
   }

   public static class SignatureAttribute extends ClassFile.AttributeInfo {
      private final short signatureIndex;

      public SignatureAttribute(short var1, short var2) {
         super(var1);
         this.signatureIndex = var2;
      }

      public String getSignature(ClassFile var1) {
         return var1.getConstantUtf8(this.signatureIndex);
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         return new ClassFile.SignatureAttribute(var0, var1.readShort());
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.signatureIndex);
      }
   }

   public static class SourceFileAttribute extends ClassFile.AttributeInfo {
      private final short sourceFileIndex;

      public SourceFileAttribute(short var1, short var2) {
         super(var1);
         this.sourceFileIndex = var2;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) throws IOException {
         return new ClassFile.SourceFileAttribute(var0, var1.readShort());
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.sourceFileIndex);
      }
   }

   public static class StackMapTableAttribute extends ClassFile.AttributeInfo {
      private final ClassFile.StackMapTableAttribute.StackMapFrame[] entries;
      public static final ClassFile.StackMapTableAttribute.VerificationTypeInfo TOP_VARIABLE_INFO = new ClassFile.StackMapTableAttribute.VerificationTypeInfo() {
         @Override
         public int category() {
            return 1;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(0);
         }

         @Override
         public String toString() {
            return "top";
         }

         @Override
         public int hashCode() {
            return 0;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 == this;
         }
      };
      public static final ClassFile.StackMapTableAttribute.VerificationTypeInfo INTEGER_VARIABLE_INFO = new ClassFile.StackMapTableAttribute.VerificationTypeInfo() {
         @Override
         public int category() {
            return 1;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(1);
         }

         @Override
         public String toString() {
            return "int";
         }

         @Override
         public int hashCode() {
            return 1;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 == this;
         }
      };
      public static final ClassFile.StackMapTableAttribute.VerificationTypeInfo FLOAT_VARIABLE_INFO = new ClassFile.StackMapTableAttribute.VerificationTypeInfo() {
         @Override
         public int category() {
            return 1;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(2);
         }

         @Override
         public String toString() {
            return "float";
         }

         @Override
         public int hashCode() {
            return 2;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 == this;
         }
      };
      public static final ClassFile.StackMapTableAttribute.VerificationTypeInfo DOUBLE_VARIABLE_INFO = new ClassFile.StackMapTableAttribute.VerificationTypeInfo() {
         @Override
         public int category() {
            return 2;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(3);
         }

         @Override
         public String toString() {
            return "double";
         }

         @Override
         public int hashCode() {
            return 3;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 == this;
         }
      };
      public static final ClassFile.StackMapTableAttribute.VerificationTypeInfo LONG_VARIABLE_INFO = new ClassFile.StackMapTableAttribute.VerificationTypeInfo() {
         @Override
         public int category() {
            return 2;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(4);
         }

         @Override
         public String toString() {
            return "long";
         }

         @Override
         public int hashCode() {
            return 4;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 == this;
         }
      };
      public static final ClassFile.StackMapTableAttribute.VerificationTypeInfo NULL_VARIABLE_INFO = new ClassFile.StackMapTableAttribute.VerificationTypeInfo() {
         @Override
         public int category() {
            return 1;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(5);
         }

         @Override
         public String toString() {
            return "NULL";
         }

         @Override
         public int hashCode() {
            return 5;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 == this;
         }
      };
      public static final ClassFile.StackMapTableAttribute.VerificationTypeInfo UNINITIALIZED_THIS_VARIABLE_INFO = new ClassFile.StackMapTableAttribute.VerificationTypeInfo() {
         @Override
         public int category() {
            return 1;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(6);
         }

         @Override
         public String toString() {
            return "uninitializedThis";
         }

         @Override
         public int hashCode() {
            return 6;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 == this;
         }
      };

      public StackMapTableAttribute(short var1, ClassFile.StackMapTableAttribute.StackMapFrame[] var2) {
         super(var1);
         this.entries = var2;
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1, ClassFile var2) throws IOException {
         ClassFile.StackMapTableAttribute.StackMapFrame[] var3 = new ClassFile.StackMapTableAttribute.StackMapFrame[var1.readUnsignedShort()];

         for (int var4 = 0; var4 < var3.length; var4++) {
            int var5 = var1.readUnsignedByte();
            ClassFile.StackMapTableAttribute.StackMapFrame var6 = var5 <= 63
               ? new ClassFile.StackMapTableAttribute.SameFrame(var5)
               : (
                  var5 <= 127
                     ? new ClassFile.StackMapTableAttribute.SameLocals1StackItemFrame(var5 - 64, loadVerificationTypeInfo(var1, var2))
                     : (
                        var5 <= 246
                           ? null
                           : (
                              var5 == 247
                                 ? new ClassFile.StackMapTableAttribute.SameLocals1StackItemFrameExtended(
                                    var1.readUnsignedShort(), loadVerificationTypeInfo(var1, var2)
                                 )
                                 : (
                                    var5 <= 250
                                       ? new ClassFile.StackMapTableAttribute.ChopFrame(var1.readUnsignedShort(), 251 - var5)
                                       : (
                                          var5 == 251
                                             ? new ClassFile.StackMapTableAttribute.SameFrameExtended(var1.readUnsignedShort())
                                             : (
                                                var5 <= 254
                                                   ? new ClassFile.StackMapTableAttribute.AppendFrame(
                                                      var1.readUnsignedShort(), loadVerificationTypeInfos(var1, var5 - 251, var2)
                                                   )
                                                   : (
                                                      var5 == 255
                                                         ? new ClassFile.StackMapTableAttribute.FullFrame(
                                                            var1.readUnsignedShort(),
                                                            loadVerificationTypeInfos(var1, var1.readUnsignedShort(), var2),
                                                            loadVerificationTypeInfos(var1, var1.readUnsignedShort(), var2)
                                                         )
                                                         : null
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               );
            if (var6 == null) {
               throw new ClassFile.ClassFileException("Invalid stack_map_frame frame_type " + var5);
            }

            var3[var4] = var6;
         }

         return new ClassFile.StackMapTableAttribute(var0, var3);
      }

      private static void storeVerificationTypeInfos(ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var0, DataOutputStream var1) throws IOException {
         for (ClassFile.StackMapTableAttribute.VerificationTypeInfo var5 : var0) {
            var5.store(var1);
         }
      }

      private static ClassFile.StackMapTableAttribute.VerificationTypeInfo[] loadVerificationTypeInfos(DataInputStream var0, int var1, ClassFile var2) throws IOException {
         ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var3 = new ClassFile.StackMapTableAttribute.VerificationTypeInfo[var1];

         for (int var4 = 0; var4 < var1; var4++) {
            var3[var4] = loadVerificationTypeInfo(var0, var2);
         }

         return var3;
      }

      private static ClassFile.StackMapTableAttribute.VerificationTypeInfo loadVerificationTypeInfo(DataInputStream var0, ClassFile var1) throws IOException {
         int var2 = 255 & var0.readByte();
         switch (var2) {
            case 0:
               return TOP_VARIABLE_INFO;
            case 1:
               return INTEGER_VARIABLE_INFO;
            case 2:
               return FLOAT_VARIABLE_INFO;
            case 3:
               return DOUBLE_VARIABLE_INFO;
            case 4:
               return LONG_VARIABLE_INFO;
            case 5:
               return NULL_VARIABLE_INFO;
            case 6:
               return UNINITIALIZED_THIS_VARIABLE_INFO;
            case 7:
               short var3 = var0.readShort();
               return new ClassFile.StackMapTableAttribute.ObjectVariableInfo(var3, var1.getConstantClassInfo(var3).getName(var1));
            case 8:
               return new ClassFile.StackMapTableAttribute.UninitializedVariableInfo(var0.readShort());
            default:
               throw new ClassFile.ClassFileException("Invalid verification_type_info tag " + var2);
         }
      }

      @Override
      protected void storeBody(DataOutputStream var1) throws IOException {
         var1.writeShort(this.entries.length);

         for (ClassFile.StackMapTableAttribute.StackMapFrame var5 : this.entries) {
            var5.store(var1);
         }
      }

      public static class AppendFrame extends ClassFile.StackMapTableAttribute.StackMapFrame {
         private final ClassFile.StackMapTableAttribute.VerificationTypeInfo[] locals;

         public AppendFrame(int var1, ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var2) {
            super(var1);
            assert var2.length >= 1 && var2.length <= 3;
            this.locals = var2;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(this.locals.length + 251);
            var1.writeShort(this.offsetDelta);
            ClassFile.StackMapTableAttribute.storeVerificationTypeInfos(this.locals, var1);
         }

         @Override
         public <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1) {
            return (T)var1.visitAppendFrame(this);
         }

         @Override
         public String toString() {
            return "append_frame(offsetDelta=" + this.offsetDelta + ", locals+=" + Arrays.toString(this.locals) + ", stack=[])";
         }
      }

      public static class ChopFrame extends ClassFile.StackMapTableAttribute.StackMapFrame {
         private final int k;

         public ChopFrame(int var1, int var2) {
            super(var1);
            assert var2 >= 1 && var2 <= 3 : var2;
            this.k = var2;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(251 - this.k);
            var1.writeShort(this.offsetDelta);
         }

         @Override
         public <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1) {
            return (T)var1.visitChopFrame(this);
         }

         @Override
         public String toString() {
            return "chop_frame(offsetDelta=" + this.offsetDelta + ", locals-=" + this.k + ", stack=[])";
         }
      }

      public static class FullFrame extends ClassFile.StackMapTableAttribute.StackMapFrame {
         private final ClassFile.StackMapTableAttribute.VerificationTypeInfo[] locals;
         private final ClassFile.StackMapTableAttribute.VerificationTypeInfo[] stack;

         public FullFrame(int var1, ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var2, ClassFile.StackMapTableAttribute.VerificationTypeInfo[] var3) {
            super(var1);
            this.locals = var2;
            this.stack = var3;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(255);
            var1.writeShort(this.offsetDelta);
            var1.writeShort(this.locals.length);
            ClassFile.StackMapTableAttribute.storeVerificationTypeInfos(this.locals, var1);
            var1.writeShort(this.stack.length);
            ClassFile.StackMapTableAttribute.storeVerificationTypeInfos(this.stack, var1);
         }

         @Override
         public <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1) {
            return (T)var1.visitFullFrame(this);
         }

         @Override
         public String toString() {
            return "full_frame(offsetDelta=" + this.offsetDelta + ", locals=" + Arrays.toString(this.locals) + ", stack=" + Arrays.toString(this.stack) + ")";
         }
      }

      public static class ObjectVariableInfo implements ClassFile.StackMapTableAttribute.VerificationTypeInfo {
         private final short constantClassInfoIndex;
         private final String fieldDescriptor;

         public ObjectVariableInfo(short var1, String var2) {
            this.constantClassInfoIndex = var1;
            this.fieldDescriptor = var2;
         }

         public short getConstantClassInfoIndex() {
            return this.constantClassInfoIndex;
         }

         @Override
         public int category() {
            return 1;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(7);
            var1.writeShort(this.constantClassInfoIndex);
         }

         @Override
         public String toString() {
            return "object(" + Descriptor.toString(this.fieldDescriptor) + ")";
         }

         @Override
         public int hashCode() {
            return 7 ^ this.constantClassInfoIndex;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 instanceof ClassFile.StackMapTableAttribute.ObjectVariableInfo
               && ((ClassFile.StackMapTableAttribute.ObjectVariableInfo)var1).constantClassInfoIndex == this.constantClassInfoIndex;
         }
      }

      public static class SameFrame extends ClassFile.StackMapTableAttribute.StackMapFrame {
         public SameFrame(int var1) {
            super(var1);
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(this.offsetDelta);
         }

         @Override
         public <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1) {
            return (T)var1.visitSameFrame(this);
         }

         @Override
         public String toString() {
            return "same_frame (offsetDelta=" + this.offsetDelta + ")";
         }
      }

      public static class SameFrameExtended extends ClassFile.StackMapTableAttribute.StackMapFrame {
         public SameFrameExtended(int var1) {
            super(var1);
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(251);
            var1.writeShort(this.offsetDelta);
         }

         @Override
         public <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1) {
            return (T)var1.visitSameFrameExtended(this);
         }

         @Override
         public String toString() {
            return "same_frame_extended(offsetDelta=" + this.offsetDelta + ", stack=[])";
         }
      }

      public static class SameLocals1StackItemFrame extends ClassFile.StackMapTableAttribute.StackMapFrame {
         private final ClassFile.StackMapTableAttribute.VerificationTypeInfo stack;

         public SameLocals1StackItemFrame(int var1, ClassFile.StackMapTableAttribute.VerificationTypeInfo var2) {
            super(var1);
            this.stack = var2;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(this.offsetDelta + 64);
            this.stack.store(var1);
         }

         @Override
         public <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1) {
            return (T)var1.visitSameLocals1StackItemFrame(this);
         }

         @Override
         public String toString() {
            return "same_locals_1_stack_item_frame(offsetDelta=" + this.offsetDelta + ", stack=[" + this.stack + "])";
         }
      }

      public static class SameLocals1StackItemFrameExtended extends ClassFile.StackMapTableAttribute.StackMapFrame {
         private final ClassFile.StackMapTableAttribute.VerificationTypeInfo stack;

         public SameLocals1StackItemFrameExtended(int var1, ClassFile.StackMapTableAttribute.VerificationTypeInfo var2) {
            super(var1);
            this.stack = var2;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(247);
            var1.writeShort(this.offsetDelta);
            this.stack.store(var1);
         }

         @Override
         public <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1) {
            return (T)var1.visitSameLocals1StackItemFrameExtended(this);
         }

         @Override
         public String toString() {
            return "same_locals_1_stack_item_frame_extended(offsetDelta=" + this.offsetDelta + ", stack=[" + this.stack + "])";
         }
      }

      public abstract static class StackMapFrame {
         final int offsetDelta;

         public StackMapFrame(int var1) {
            assert var1 >= 0 && var1 <= 65535;
            this.offsetDelta = var1;
         }

         public abstract <T> T accept(ClassFile.StackMapTableAttribute.StackMapFrameVisitor<T> var1);

         public abstract void store(DataOutputStream var1) throws IOException;
      }

      public interface StackMapFrameVisitor<T> {
         T visitSameFrame(ClassFile.StackMapTableAttribute.SameFrame var1);

         T visitSameLocals1StackItemFrame(ClassFile.StackMapTableAttribute.SameLocals1StackItemFrame var1);

         T visitSameLocals1StackItemFrameExtended(ClassFile.StackMapTableAttribute.SameLocals1StackItemFrameExtended var1);

         T visitChopFrame(ClassFile.StackMapTableAttribute.ChopFrame var1);

         T visitSameFrameExtended(ClassFile.StackMapTableAttribute.SameFrameExtended var1);

         T visitAppendFrame(ClassFile.StackMapTableAttribute.AppendFrame var1);

         T visitFullFrame(ClassFile.StackMapTableAttribute.FullFrame var1);
      }

      public static class UninitializedVariableInfo implements ClassFile.StackMapTableAttribute.VerificationTypeInfo {
         public short offset;

         public UninitializedVariableInfo(short var1) {
            this.offset = var1;
         }

         @Override
         public int category() {
            return 1;
         }

         @Override
         public void store(DataOutputStream var1) throws IOException {
            var1.writeByte(8);
            var1.writeShort(this.offset);
         }

         @Override
         public String toString() {
            return "uninitialized(offset=" + this.offset + ")";
         }

         @Override
         public int hashCode() {
            return 8 ^ this.offset;
         }

         @Override
         public boolean equals(@Nullable Object var1) {
            return var1 instanceof ClassFile.StackMapTableAttribute.UninitializedVariableInfo
               && ((ClassFile.StackMapTableAttribute.UninitializedVariableInfo)var1).offset == this.offset;
         }
      }

      public interface VerificationTypeInfo {
         int category();

         void store(DataOutputStream var1) throws IOException;
      }
   }

   public static final class StringElementValue extends ClassFile.ConstantElementValue {
      public StringElementValue(short var1) {
         super((byte)115, var1);
      }

      @Override
      protected <R, EX extends Throwable> R accept(ClassFile.ConstantElementValue.Visitor<R, EX> var1) throws EX {
         return (R)var1.visitStringElementValue(this);
      }
   }

   public static class SyntheticAttribute extends ClassFile.AttributeInfo {
      SyntheticAttribute(short var1) {
         super(var1);
      }

      private static ClassFile.AttributeInfo loadBody(short var0, DataInputStream var1) {
         return new ClassFile.SyntheticAttribute(var0);
      }

      @Override
      protected void storeBody(DataOutputStream var1) {
      }
   }
}
