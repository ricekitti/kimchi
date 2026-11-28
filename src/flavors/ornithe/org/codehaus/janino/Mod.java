package org.codehaus.janino;

public final class Mod {
   public static final short NONE = 0;
   public static final short PUBLIC = 1;
   public static final short PRIVATE = 2;
   public static final short PROTECTED = 4;
   public static final short PACKAGE = 0;
   public static final short PPP = 7;
   public static final short STATIC = 8;
   public static final short FINAL = 16;
   public static final short SUPER = 32;
   public static final short SYNCHRONIZED = 32;
   public static final short VOLATILE = 64;
   public static final short BRIDGE = 64;
   public static final short TRANSIENT = 128;
   public static final short VARARGS = 128;
   public static final short NATIVE = 256;
   public static final short INTERFACE = 512;
   public static final short ABSTRACT = 1024;
   public static final short STRICTFP = 2048;
   public static final short SYNTHETIC = 4096;
   public static final short ANNOTATION = 8192;
   public static final short ENUM = 16384;

   private Mod() {
   }

   public static boolean isPublicAccess(short var0) {
      return (var0 & 7) == 1;
   }

   public static boolean isPrivateAccess(short var0) {
      return (var0 & 7) == 2;
   }

   public static boolean isProtectedAccess(short var0) {
      return (var0 & 7) == 4;
   }

   public static boolean isPackageAccess(short var0) {
      return (var0 & 7) == 0;
   }

   public static short changeAccess(short var0, short var1) {
      return (short)(var0 & -8 | var1);
   }

   public static boolean isStatic(short var0) {
      return (var0 & 8) != 0;
   }

   public static boolean isFinal(short var0) {
      return (var0 & 16) != 0;
   }

   public static boolean isSuper(short var0) {
      return (var0 & 32) != 0;
   }

   public static boolean isSynchronized(short var0) {
      return (var0 & 32) != 0;
   }

   public static boolean isVolatile(short var0) {
      return (var0 & 64) != 0;
   }

   public static boolean isBridge(short var0) {
      return (var0 & 64) != 0;
   }

   public static boolean isTransient(short var0) {
      return (var0 & 128) != 0;
   }

   public static boolean isVarargs(short var0) {
      return (var0 & 128) != 0;
   }

   public static boolean isNative(short var0) {
      return (var0 & 256) != 0;
   }

   public static boolean isInterface(short var0) {
      return (var0 & 512) != 0;
   }

   public static boolean isAbstract(short var0) {
      return (var0 & 1024) != 0;
   }

   public static boolean isStrictfp(short var0) {
      return (var0 & 2048) != 0;
   }

   public static boolean isSynthetic(short var0) {
      return (var0 & 4096) != 0;
   }

   public static boolean isAnnotation(short var0) {
      return (var0 & 8192) != 0;
   }

   public static boolean isEnum(short var0) {
      return (var0 & 16384) != 0;
   }
}
