package org.codehaus.janino;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.codehaus.commons.compiler.InternalCompilerException;
import org.codehaus.commons.nullanalysis.Nullable;

public final class Descriptor {
   public static final String VOID = "V";
   public static final String BYTE = "B";
   public static final String CHAR = "C";
   public static final String DOUBLE = "D";
   public static final String FLOAT = "F";
   public static final String INT = "I";
   public static final String LONG = "J";
   public static final String SHORT = "S";
   public static final String BOOLEAN = "Z";
   public static final String JAVA_LANG_ANNOTATION_RETENTION = "Ljava/lang/annotation/Retention;";
   public static final String JAVA_LANG_OVERRIDE = "Ljava/lang/Override;";
   public static final String JAVA_LANG_ASSERTIONERROR = "Ljava/lang/AssertionError;";
   public static final String JAVA_LANG_BOOLEAN = "Ljava/lang/Boolean;";
   public static final String JAVA_LANG_BYTE = "Ljava/lang/Byte;";
   public static final String JAVA_LANG_CHARACTER = "Ljava/lang/Character;";
   public static final String JAVA_LANG_CLASS = "Ljava/lang/Class;";
   public static final String JAVA_LANG_DOUBLE = "Ljava/lang/Double;";
   public static final String JAVA_LANG_ENUM = "Ljava/lang/Enum;";
   public static final String JAVA_LANG_ERROR = "Ljava/lang/Error;";
   public static final String JAVA_LANG_EXCEPTION = "Ljava/lang/Exception;";
   public static final String JAVA_LANG_FLOAT = "Ljava/lang/Float;";
   public static final String JAVA_LANG_INTEGER = "Ljava/lang/Integer;";
   public static final String JAVA_LANG_LONG = "Ljava/lang/Long;";
   public static final String JAVA_LANG_OBJECT = "Ljava/lang/Object;";
   public static final String JAVA_LANG_RUNTIMEEXCEPTION = "Ljava/lang/RuntimeException;";
   public static final String JAVA_LANG_SHORT = "Ljava/lang/Short;";
   public static final String JAVA_LANG_STRING = "Ljava/lang/String;";
   public static final String JAVA_LANG_STRINGBUILDER = "Ljava/lang/StringBuilder;";
   public static final String JAVA_LANG_SYSTEM = "Ljava/lang/System;";
   public static final String JAVA_LANG_THROWABLE = "Ljava/lang/Throwable;";
   public static final String JAVA_LANG_VOID = "Ljava/lang/Void;";
   public static final String JAVA_IO_SERIALIZABLE = "Ljava/io/Serializable;";
   public static final String JAVA_LANG_CLONEABLE = "Ljava/lang/Cloneable;";
   public static final String JAVA_LANG_ITERABLE = "Ljava/lang/Iterable;";
   public static final String JAVA_UTIL_ITERATOR = "Ljava/util/Iterator;";
   private static final Map<String, String> DESCRIPTOR_TO_CLASSNAME;
   private static final Map<String, String> CLASS_NAME_TO_DESCRIPTOR;

   private Descriptor() {
   }

   public static boolean isReference(String var0) {
      return var0.length() > 1;
   }

   public static boolean isClassOrInterfaceReference(String var0) {
      return var0.charAt(0) == 'L';
   }

   public static boolean isArrayReference(String var0) {
      return var0.charAt(0) == '[';
   }

   public static String getComponentDescriptor(String var0) {
      if (var0.charAt(0) != '[') {
         throw new InternalCompilerException("Cannot determine component descriptor from non-array descriptor \"" + var0 + "\"");
      } else {
         return var0.substring(1);
      }
   }

   public static short size(String var0) {
      if (var0.equals("V")) {
         return 0;
      } else if (hasSize1(var0)) {
         return 1;
      } else if (hasSize2(var0)) {
         return 2;
      } else {
         throw new InternalCompilerException("No size defined for type \"" + toString(var0) + "\"");
      }
   }

   public static boolean hasSize1(String var0) {
      return var0.length() == 1 ? "BCFISZ".indexOf(var0) != -1 : isReference(var0);
   }

   public static boolean hasSize2(String var0) {
      return var0.equals("J") || var0.equals("D");
   }

   public static String toString(String var0) {
      int var1 = 0;
      StringBuilder var2 = new StringBuilder();
      if (var0.charAt(0) == '(') {
         var1++;
         var2.append("(");

         for (; var1 < var0.length() && var0.charAt(var1) != ')'; var1 = toString(var0, var1, var2)) {
            if (var1 != 1) {
               var2.append(", ");
            }
         }

         if (var1 >= var0.length()) {
            throw new InternalCompilerException("Invalid descriptor \"" + var0 + "\"");
         }

         var2.append(") => ");
         var1++;
      }

      toString(var0, var1, var2);
      return var2.toString();
   }

   private static int toString(String var0, int var1, StringBuilder var2) {
      int var3 = 0;

      while (var1 < var0.length() && var0.charAt(var1) == '[') {
         var3++;
         var1++;
      }

      if (var1 >= var0.length()) {
         throw new InternalCompilerException("Invalid descriptor \"" + var0 + "\"");
      }

      switch (var0.charAt(var1)) {
         case 'B':
            var2.append("byte");
            break;
         case 'C':
            var2.append("char");
            break;
         case 'D':
            var2.append("double");
            break;
         case 'E':
         case 'G':
         case 'H':
         case 'K':
         case 'M':
         case 'N':
         case 'O':
         case 'P':
         case 'Q':
         case 'R':
         case 'T':
         case 'U':
         case 'W':
         case 'X':
         case 'Y':
         default:
            throw new InternalCompilerException("Invalid descriptor \"" + var0 + "\"");
         case 'F':
            var2.append("float");
            break;
         case 'I':
            var2.append("int");
            break;
         case 'J':
            var2.append("long");
            break;
         case 'L':
            int var4 = var0.indexOf(59, var1);
            if (var4 == -1) {
               throw new InternalCompilerException("Invalid descriptor \"" + var0 + "\"");
            }

            var2.append(var0.substring(var1 + 1, var4).replace('/', '.'));
            var1 = var4;
            break;
         case 'S':
            var2.append("short");
            break;
         case 'V':
            var2.append("void");
            break;
         case 'Z':
            var2.append("boolean");
      }

      while (var3 > 0) {
         var2.append("[]");
         var3--;
      }

      return var1 + 1;
   }

   public static String fromClassName(String var0) {
      String var1 = CLASS_NAME_TO_DESCRIPTOR.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         return var0.startsWith("[") ? var0.replace('.', '/') : 'L' + var0.replace('.', '/') + ';';
      }
   }

   public static String fromInternalForm(String var0) {
      return var0.charAt(0) == '[' ? var0 : 'L' + var0 + ';';
   }

   public static String toClassName(String var0) {
      String var1 = DESCRIPTOR_TO_CLASSNAME.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         char var2 = var0.charAt(0);
         if (var2 == 'L' && var0.endsWith(";")) {
            return var0.substring(1, var0.length() - 1).replace('/', '.');
         } else if (var2 == '[') {
            return var0.replace('/', '.');
         } else {
            throw new InternalCompilerException("(Invalid field descriptor \"" + var0 + "\")");
         }
      }
   }

   public static String toInternalForm(String var0) {
      if (var0.charAt(0) != 'L') {
         throw new InternalCompilerException("Attempt to convert non-class descriptor \"" + var0 + "\" into internal form");
      } else {
         return var0.substring(1, var0.length() - 1);
      }
   }

   public static boolean isPrimitive(String var0) {
      return var0.length() == 1 && "VBCDFIJSZ".indexOf(var0.charAt(0)) != -1;
   }

   public static boolean isPrimitiveNumeric(String var0) {
      return var0.length() == 1 && "BDFIJSC".indexOf(var0.charAt(0)) != -1;
   }

   @Nullable
   public static String getPackageName(String var0) {
      if (var0.charAt(0) != 'L') {
         throw new InternalCompilerException("Attempt to get package name of non-class descriptor \"" + var0 + "\"");
      }

      int var1 = var0.lastIndexOf(47);
      return var1 == -1 ? null : var0.substring(1, var1).replace('/', '.');
   }

   public static boolean areInSamePackage(String var0, String var1) {
      String var2 = getPackageName(var0);
      String var3 = getPackageName(var1);
      return var2 == null ? var3 == null : var2.equals(var3);
   }

   static {
      HashMap var0 = new HashMap();
      var0.put("V", "void");
      var0.put("B", "byte");
      var0.put("C", "char");
      var0.put("D", "double");
      var0.put("F", "float");
      var0.put("I", "int");
      var0.put("J", "long");
      var0.put("S", "short");
      var0.put("Z", "boolean");
      var0.put("Ljava/lang/Override;", "java.lang.Override");
      var0.put("Ljava/lang/AssertionError;", "java.lang.AssertionError");
      var0.put("Ljava/lang/Boolean;", "java.lang.Boolean");
      var0.put("Ljava/lang/Byte;", "java.lang.Byte");
      var0.put("Ljava/lang/Character;", "java.lang.Character");
      var0.put("Ljava/lang/Class;", "java.lang.Class");
      var0.put("Ljava/lang/Double;", "java.lang.Double");
      var0.put("Ljava/lang/Exception;", "java.lang.Exception");
      var0.put("Ljava/lang/Error;", "java.lang.Error");
      var0.put("Ljava/lang/Float;", "java.lang.Float");
      var0.put("Ljava/lang/Integer;", "java.lang.Integer");
      var0.put("Ljava/lang/Long;", "java.lang.Long");
      var0.put("Ljava/lang/Object;", "java.lang.Object");
      var0.put("Ljava/lang/RuntimeException;", "java.lang.RuntimeException");
      var0.put("Ljava/lang/Short;", "java.lang.Short");
      var0.put("Ljava/lang/String;", "java.lang.String");
      var0.put("Ljava/lang/StringBuilder;", "java.lang.StringBuilder");
      var0.put("Ljava/lang/Throwable;", "java.lang.Throwable");
      var0.put("Ljava/io/Serializable;", "java.io.Serializable");
      var0.put("Ljava/lang/Cloneable;", "java.lang.Cloneable");
      var0.put("Ljava/lang/Iterable;", "java.lang.Iterable");
      var0.put("Ljava/util/Iterator;", "java.util.Iterator");
      DESCRIPTOR_TO_CLASSNAME = Collections.unmodifiableMap(var0);
      var0 = new HashMap();

      for (Entry var2 : DESCRIPTOR_TO_CLASSNAME.entrySet()) {
         var0.put(var2.getValue(), var2.getKey());
      }

      CLASS_NAME_TO_DESCRIPTOR = Collections.unmodifiableMap(var0);
   }
}
