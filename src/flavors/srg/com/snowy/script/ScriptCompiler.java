package com.snowy.script;

import com.snowy.auth.S;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.net.URLClassLoader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;
import javax.tools.JavaFileObject.Kind;
import org.codehaus.commons.compiler.CompileException;
import org.codehaus.janino.SimpleCompiler;

final class ScriptCompiler {
   private static final Pattern LINE = Pattern.compile(S.d("fHXV4++fyKBpMXkrXITNH0Iq/X2PMJfcBC8=", 249965227));

   private ScriptCompiler() {
   }

   static Class<?> compile(String var0, String var1, int var2, String var3) throws ScriptCompiler.CompileError {
      String var4 = null;
      JavaCompiler var5 = null;

      try {
         var5 = ToolProvider.getSystemJavaCompiler();
      } catch (Throwable var9) {
      }

      if (var5 != null) {
         try {
            return withJavac(var5, var0, var1);
         } catch (ScriptCompiler.CompileError var7) {
            var4 = fixLines(var7.getMessage(), var2);
         } catch (Throwable var8) {
            var4 = null;
         }
      }

      try {
         return withJanino(var0, var1, var3);
      } catch (ScriptCompiler.CompileError var10) {
         if (var4 != null
            && !var4.contains(S.d("675euYnDYRcTfGpLnyECqPAo", 1799342478))
            && !var4.contains(S.d("Wad0NEA3wA6jy38onMg1jgLEuVA=", -594349103))
            && !var4.contains(S.d("1kudjO3DtEFCFZjuh18M9Zkpi5BbAsevABw=", -1941301203))) {
            throw new ScriptCompiler.CompileError(var4);
         } else {
            throw new ScriptCompiler.CompileError(fixLines(var10.getMessage(), var2));
         }
      }
   }

   private static Class<?> withJanino(String var0, String var1, String var2) throws ScriptCompiler.CompileError {
      SimpleCompiler var3 = new SimpleCompiler();
      var3.setParentClassLoader(new ClassLoader(ScriptCompiler.class.getClassLoader()) {
         @Override
         protected Class<?> loadClass(String var1, boolean var2x) throws ClassNotFoundException {
            Class var3x;
            try {
               var3x = super.loadClass(var1, var2x);
            } catch (ClassNotFoundException var5) {
               throw new ClassNotFoundException(var1);
            }

            if (var1.indexOf(46) < 0 && var3x != null && var3x.getName().indexOf(46) >= 0) {
               throw new ClassNotFoundException(var1);
            } else {
               return var3x;
            }
         }
      });
      var3.setDebuggingInformation(true, true, true);

      try {
         var3.cook(var2 + S.d("N/uRI6AclihCbw==", 1789492466), var1);
         return var3.getClassLoader().loadClass(var0);
      } catch (CompileException var6) {
         throw new ScriptCompiler.CompileError(var6.getMessage());
      } catch (ClassNotFoundException var7) {
         throw new ScriptCompiler.CompileError(
            S.d("0wGbYwgvhny+LxY/9fQAfv+QKO7jSkHEO+gNuvijUqfqj5hiMATfqv9WabEt0i08VBdiXmAMQ/0EVDDrZw6UXCWJuGBGcEjL8K4PVjZs", 2014018733) + var7.getMessage()
         );
      } catch (RuntimeException var8) {
         Throwable var5 = var8;

         while (var5.getCause() != null && var5.getCause() != var5) {
            var5 = var5.getCause();
         }

         throw new ScriptCompiler.CompileError(var8.getMessage() + (var5 != var8 ? S.d("kMcSdgsw", -1431914594) + var5 : ""));
      }
   }

   private static Class<?> withJavac(JavaCompiler var0, String var1, final String var2) throws Exception {
      File var3 = Files.createTempDirectory(S.d("cAvflUnAR8k1SAN4Sc1Z9RR65hzu9ir5", -259410377)).toFile();
      var3.deleteOnExit();
      SimpleJavaFileObject var4 = new SimpleJavaFileObject(
         URI.create(S.d("aR53Yehninex8cOAkXD4osEeMYM=", 1392613823) + var1.replace('.', '/') + Kind.SOURCE.extension), Kind.SOURCE
      ) {
         @Override
         public CharSequence getCharContent(boolean var1) {
            return var2;
         }
      };
      DiagnosticCollector var5 = new DiagnosticCollector();
      StandardJavaFileManager var6 = var0.getStandardFileManager(var5, null, StandardCharsets.UTF_8);
      var6.setLocation(StandardLocation.CLASS_OUTPUT, Arrays.asList(var3));
      String var7 = snowyClasspath() + File.pathSeparator + System.getProperty(S.d("LlzHU+OZlyA32EoE+OXuOuIIBhP0sdx+0gDYZRIj", 982300841), "");
      boolean var8 = var0.getTask(
            null,
            var6,
            var5,
            Arrays.asList(
               S.d("3oVkABxtYsPzohM9n5PYaJ8MA6Q=", -703967455),
               S.d("yp6FaaWJRToN5nZyfp+w7SNkNFk=", -1217090179),
               var7,
               S.d("DA2yUgizHxoyDS1/mLE=", 994470132),
               S.d("zx4+8Q==", 614812216),
               S.d("1Qw8yn+cKVCX2+FwrlY=", 1283952297),
               S.d("/34yzPoS", 32019973),
               S.d("JTNmxufvF//V3hoWdNE=", -1485927254),
               S.d("H9Ovk9pH", -1006226316)
            ),
            null,
            Arrays.asList(var4)
         )
         .call();
      var6.close();
      if (var8) {
         URLClassLoader var12 = new URLClassLoader(new URL[]{var3.toURI().toURL()}, ScriptCompiler.class.getClassLoader());
         return var12.loadClass(var1);
      }

      StringBuilder var9 = new StringBuilder();

      for (Diagnostic var11 : var5.getDiagnostics()) {
         if (var11.getKind() == javax.tools.Diagnostic.Kind.ERROR) {
            var9.append(S.d("tzR2iNVUAokzBg==", 1374389428)).append(var11.getLineNumber()).append(S.d("yF5RVA==", 1400390000)).append(var11.getMessage(null));
            break;
         }
      }

      throw new ScriptCompiler.CompileError(var9.length() == 0 ? S.d("XcT8afYB9l0l4GJr2tFt+na7u7yiksIhdckTnT6R", -1916707617) : var9.toString());
   }

   private static String snowyClasspath() throws Exception {
      URL var0 = ScriptDefaults.class.getProtectionDomain().getCodeSource().getLocation();
      String var1 = URLDecoder.decode(var0.getPath(), S.d("pnIiwRFGIcD70Q==", 390941410));
      if (var1.startsWith(S.d("M+wO0qO2wZSrjw==", -911170143))) {
         var1 = var1.substring(5);
      }

      int var2 = var1.indexOf(S.d("/6E=", 890506916));
      if (var2 >= 0) {
         var1 = var1.substring(0, var2);
      }

      if (var1.matches(S.d("pbPRIYUl2yoREJ+BHD9MCM2/Hz1wSY3PvXTZjw==", 651680837))) {
         var1 = var1.substring(1);
      }

      if (!new File(var1).exists()) {
         throw new IllegalStateException(
            S.d(
               "zQc5gYPIA2hmS24vE0+hjlFOPsaPq09lpeW3QEIPqUizwo4KTZHN0+UhtGC2kQmt1IjQPIyc5Wl4rY/kM53CNU+kdEGuAbnwkFvNIyR9CZHEY4iDTUwJlaHbfTeZsIhNRYKzgl6zn4LnKPjo9K3O6dJrhZQWkA==",
               -2049710160
            )
         );
      } else {
         return var1;
      }
   }

   private static String fixLines(String var0, int var1) {
      if (var0 == null) {
         return S.d("1Pk25pzeljpSUMBvtBviHbyFspUMoxCFBYEJcspA", 1886617258);
      }

      Matcher var2 = LINE.matcher(var0);
      StringBuffer var3 = new StringBuffer();

      while (var2.find()) {
         int var4 = Integer.parseInt(var2.group(1)) - var1;
         var2.appendReplacement(var3, S.d("Q/9xP7PWHSuO9A==", 359748523) + Math.max(1, var4));
      }

      var2.appendTail(var3);
      return var3.toString()
         .replaceAll(S.d("dOINOOkMeLoFwTW3gykJjMqFLBwFpN1nj4kQammF2nv+LQ==", -1191729578), "")
         .replaceAll(S.d("avCxXb0rqUR/NDiaoS6YBgi1x12xe9DfJIF+7Zzq", -105102787), "")
         .replaceFirst(S.d("cFuKYmjooEeqhj4sGGvDwdP4IUIg61C8JczjanUpi1HLUw==", 688595986), S.d("ZaT8hZnB9ds=", -1083964966));
   }

   static final class CompileError extends Exception {
      CompileError(String var1) {
         super(var1);
      }
   }
}
